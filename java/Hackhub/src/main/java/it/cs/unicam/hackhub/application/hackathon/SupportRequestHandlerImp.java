package it.cs.unicam.hackhub.application.hackathon;

import lombok.AllArgsConstructor;
import org.springframework.context.annotation.Primary;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import it.cs.unicam.hackhub.application.calendar.CalendarHandler;
import it.cs.unicam.hackhub.domain.hackathon.model.Hackathon;
import it.cs.unicam.hackhub.domain.hackathon.repository.HackathonRepository;
import it.cs.unicam.hackhub.domain.staff.model.Staff;
import it.cs.unicam.hackhub.domain.staff.repository.StaffRepository;
import it.cs.unicam.hackhub.domain.support.model.RequestState;
import it.cs.unicam.hackhub.domain.support.model.SupportRequest;
import it.cs.unicam.hackhub.domain.support.repository.SupportRequestRepository;
import it.cs.unicam.hackhub.domain.team.model.Team;
import it.cs.unicam.hackhub.domain.user.model.User;
import it.cs.unicam.hackhub.domain.user.repository.UserRepository;
import it.cs.unicam.hackhub.domain.utils.TimeRange;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Objects;

/**
 * Default implementation of {@link SupportRequestHandler}.
 */
@Service
@Primary
@AllArgsConstructor
public class SupportRequestHandlerImp implements SupportRequestHandler {

    private final SupportRequestRepository supportRequestRepository;
    private final HackathonRepository hackathonRepository;
    private final UserRepository userRepository;
    private final StaffRepository staffRepository;
    private final CalendarHandler calendarHandler;

    @Override
    public String requestSupport(String userEmail, Long hackathonId, String mentorEmail,
                                 LocalDate date, LocalTime startTime, LocalTime endTime) {
        User user = userRepository.findById(userEmail)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));

        Team team = user.getTeam();
        if (team == null) {
            throw new IllegalArgumentException("User does not belong to any team");
        }
        if (!team.isLeader(userEmail)) {
            throw new AccessDeniedException("Only the team leader can request a support call");
        }

        Hackathon hackathon = hackathonRepository.findById(hackathonId)
                .orElseThrow(() -> new IllegalArgumentException("Hackathon not found"));

        if (!hackathon.hasTeam(team)) {
            throw new IllegalArgumentException("Team is not participating in this hackathon");
        }
        if (!hackathon.inProgress()) {
            throw new IllegalStateException("Support calls can only be requested while the hackathon is in progress");
        }
        if (!hackathon.isMentor(mentorEmail)) {
            throw new IllegalArgumentException("Selected staff member is not a mentor for this hackathon");
        }

        Staff mentor = staffRepository.findById(mentorEmail)
                .orElseThrow(() -> new IllegalArgumentException("Mentor not found"));

        validateDateWithinHackathon(date, hackathon);
        TimeRange requestedSlot = validateOneHourSlot(startTime, endTime);
        ensureMentorSlotAvailable(mentorEmail, date, requestedSlot, null);

        SupportRequest supportRequest = SupportRequest.builder()
                .team(team)
                .hackathon(hackathon)
                .mentor(mentor)
                .date(date)
                .timeRange(requestedSlot)
                .state(RequestState.PENDING)
                .build();

        supportRequestRepository.save(supportRequest);

        return "Support request submitted";
    }

    @Override
    public String acceptSupportRequest(String mentorEmail, Long requestId) {
        SupportRequest request = getSupportRequest(requestId);
        if (!request.isMentor(mentorEmail)) {
            throw new AccessDeniedException("Access denied");
        }

        ensureMentorSlotAvailable(mentorEmail, request.getDate(), request.getTimeRange(), request.getId());

        String callLink = calendarHandler.scheduleCall(
                mentorEmail,
                request.getTeam().getName(),
                request.getDate(),
                request.getTimeRange()
        );

        request.accept(callLink);
        supportRequestRepository.save(request);

        return callLink;
    }

    @Override
    public String declineSupportRequest(String mentorEmail, Long requestId,
                                        LocalDate proposedDate, LocalTime proposedStartTime, LocalTime proposedEndTime) {
        SupportRequest request = getSupportRequest(requestId);
        if (!request.isMentor(mentorEmail)) {
            throw new AccessDeniedException("Access denied");
        }

        if (proposedDate != null && proposedStartTime != null && proposedEndTime != null) {
            validateDateWithinHackathon(proposedDate, request.getHackathon());
            TimeRange proposedSlot = validateOneHourSlot(proposedStartTime, proposedEndTime);
            ensureMentorSlotAvailable(mentorEmail, proposedDate, proposedSlot, request.getId());

            request.declineWithProposal(proposedDate, proposedStartTime, proposedEndTime);
            supportRequestRepository.save(request);
            return "Support request declined with alternative proposal";
        }

        request.decline();
        supportRequestRepository.save(request);
        return "Support request declined";
    }

    @Override
    public String cancelSupportRequest(String userEmail, Long requestId) {
        SupportRequest request = getSupportRequest(requestId);
        if (!request.isLeader(userEmail)) {
            throw new AccessDeniedException("Access denied");
        }

        boolean wasScheduled = request.getState() == RequestState.SCHEDULED;
        request.cancel();

        if (wasScheduled) {
            calendarHandler.cancelCall(
                    request.getMentor().getEmail(),
                    request.getDate(),
                    request.getTimeRange()
            );
        }

        supportRequestRepository.save(request);
        return "Support request cancelled";
    }

    private SupportRequest getSupportRequest(Long requestId) {
        return supportRequestRepository.findById(requestId)
                .orElseThrow(() -> new IllegalArgumentException("Support request not found"));
    }

    private void validateDateWithinHackathon(LocalDate date, Hackathon hackathon) {
        if (date == null ||
                date.isBefore(hackathon.getHackathonPeriod().getStartDate()) ||
                date.isAfter(hackathon.getHackathonPeriod().getEndDate())) {
            throw new IllegalArgumentException("Date must be within the hackathon period");
        }
    }

    private TimeRange validateOneHourSlot(LocalTime startTime, LocalTime endTime) {
        TimeRange range = new TimeRange(startTime, endTime);
        if (!range.validSlot()) {
            throw new IllegalArgumentException("Support call slot must be exactly one full hour");
        }
        return range;
    }

    private void ensureMentorSlotAvailable(String mentorEmail, LocalDate date, TimeRange candidate, Long excludeRequestId) {
        List<SupportRequest> blockingRequests = supportRequestRepository.findAllBlockingRequests(mentorEmail, date);

        boolean overlap = blockingRequests.stream()
                .filter(r -> !Objects.equals(r.getId(), excludeRequestId))
                .map(SupportRequest::getTimeRange)
                .anyMatch(existing -> existing != null &&
                        candidate.getStartTime().isBefore(existing.getEndTime()) &&
                        candidate.getEndTime().isAfter(existing.getStartTime()));

        if (overlap) {
            throw new IllegalStateException("The selected time slot is already occupied for this mentor");
        }
    }
}