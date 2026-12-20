package it.cs.unicam.hackhub.application.hackathon;

import lombok.AllArgsConstructor;
import org.springframework.context.annotation.Primary;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import it.cs.unicam.hackhub.application.dto.command.CreateHackathonCommand;
import it.cs.unicam.hackhub.application.dto.mapper.HackathonMapper;
import it.cs.unicam.hackhub.application.dto.response.HackathonAssignedResponse;
import it.cs.unicam.hackhub.application.dto.response.HackathonResponse;
import it.cs.unicam.hackhub.application.payment.PaymentHandler;
import it.cs.unicam.hackhub.domain.hackathon.model.Hackathon;
import it.cs.unicam.hackhub.domain.hackathon.repository.HackathonRepository;
import it.cs.unicam.hackhub.domain.staff.model.Staff;
import it.cs.unicam.hackhub.domain.staff.repository.StaffRepository;
import it.cs.unicam.hackhub.domain.team.model.Team;
import it.cs.unicam.hackhub.domain.user.model.User;
import it.cs.unicam.hackhub.domain.user.repository.UserRepository;

import java.util.HashSet;
import java.util.List;
import java.util.Objects;

/**
 * Default implementation of {@link HackathonHandler} managing hackathon creation,
 * staff assignments, winner declaration, and query operations.
 */
@Service
@Primary
@AllArgsConstructor
public class HackathonHandlerImp implements HackathonHandler {

    private final HackathonRepository hackathonRepository;
    private final StaffRepository staffRepository;
    private final UserRepository userRepository;
    private final PaymentHandler paymentHandler;

    private final HackathonMapper hackathonMapper;

    @Override
    public String createHackathon(CreateHackathonCommand request) {
        checkLogicDateOrder(request);
        checkSelfStaff(request);

        Staff organizer = staffRepository.findById(request.organizerEmail()).orElse(null);
        Staff judge = staffRepository.findById(request.judgeEmail()).orElse(null);
        List<Staff> mentors = request.mentorsEmails().stream()
                .map(e -> staffRepository.findById(e).orElse(null))
                .filter(Objects::nonNull)
                .toList();

        if (organizer == null || judge == null || mentors.size() != request.mentorsEmails().size()) {
            throw new IllegalArgumentException("Staff not found");
        }

        Hackathon hackathon = new Hackathon(
                request.name(),
                request.location(),
                request.subscriptionDeadline(),
                request.hackathonPeriod(),
                request.maxTeamSize(),
                request.requirements(),
                request.prize(),
                organizer,
                judge,
                new HashSet<>(mentors)
        );

        hackathonRepository.save(hackathon);

        return "Hackathon " + hackathon.getName() + " created";
    }

    @Override
    public String declareWinner(String organizerEmail, Long hackathonId, String teamName) {
        Hackathon hackathon = getHackathon(hackathonId);
        if (!hackathon.isOrganizer(organizerEmail)) {
            throw new AccessDeniedException("Access denied");
        }

        hackathon.declareWinner(teamName);
        paymentHandler.transferPrize(hackathon.getPrize(), teamName);
        hackathonRepository.save(hackathon);

        return "winner added";
    }

    @Override
    public String addMentors(String organizerEmail, Long hackathonId, List<String> mentorsList) {
        Hackathon hackathon = getHackathon(hackathonId);
        if (!hackathon.isOrganizer(organizerEmail)) {
            throw new AccessDeniedException("Access denied");
        }

        checkStaffAlreadyPresent(mentorsList, hackathon);

        List<Staff> mentors = staffRepository.findAllById(mentorsList);
        if (mentors.size() != mentorsList.size()) {
            throw new IllegalArgumentException("Mentors not found");
        }

        hackathon.addMentors(mentors);
        hackathonRepository.save(hackathon);

        return "Mentors added";
    }

    @Override
    public List<HackathonResponse> getPublicHackathons() {
        return hackathonRepository.findPublicHackathons().stream()
                .map(hackathonMapper::hackathonToHackathonResponse)
                .toList();
    }

    @Override
    public HackathonResponse getHackathonDetails(Long hackathonId) {
        return hackathonMapper.hackathonToHackathonResponse(getHackathon(hackathonId));
    }

    @Override
    public List<HackathonResponse> getAllHackathons() {
        return hackathonRepository.findAll().stream()
                .map(hackathonMapper::hackathonToHackathonResponse)
                .toList();
    }

    @Override
    public List<HackathonAssignedResponse> getAssignedHackathons(String staffEmail) {
        return hackathonRepository.findAllWhereIsStaff(staffEmail).stream()
                .map(h -> hackathonMapper.hackathonToAssignedHackathon(h, staffEmail))
                .toList();
    }

    @Override
    public List<HackathonResponse> getParticipatingHackathons(String user) {
        User userRepo = userRepository.findById(user)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));
        Team team = userRepo.getTeam();
        if (team == null) {
            throw new IllegalArgumentException("Team not found");
        }

        List<Hackathon> hackathons = hackathonRepository.findAllByParticipatingTeam(team.getName());
        if (hackathons.isEmpty()) {
            throw new IllegalArgumentException("Team not in a hackathon");
        }

        return hackathons.stream()
                .map(hackathonMapper::hackathonToHackathonResponse)
                .toList();
    }

    private Hackathon getHackathon(Long hackathonId) {
        return hackathonRepository.findById(hackathonId)
                .orElseThrow(() -> new IllegalArgumentException("Hackathon not found"));
    }

    private void checkStaffAlreadyPresent(List<String> mentorsList, Hackathon hackathon) {
        for (String email : mentorsList) {
            if (hackathon.containsStaff(email)) {
                throw new IllegalArgumentException("Staff member already assigned to this hackathon: " + email);
            }
        }
    }

    private void checkSelfStaff(CreateHackathonCommand request) {
        if (request.organizerEmail().equals(request.judgeEmail())
                || request.mentorsEmails().contains(request.organizerEmail())
                || request.mentorsEmails().contains(request.judgeEmail())) {
            throw new IllegalArgumentException("Organizer, judge, and mentors must be distinct users");
        }
    }

    private void checkLogicDateOrder(CreateHackathonCommand request) {
        if (request.subscriptionDeadline() != null
                && request.hackathonPeriod() != null
                && request.hackathonPeriod().startDate() != null
                && request.subscriptionDeadline().isAfter(request.hackathonPeriod().startDate())) {
            throw new IllegalArgumentException("Subscription deadline must precede hackathon start date");
        }
    }
}