package it.cs.unicam.hackhub.application.hackathon;

import lombok.AllArgsConstructor;
import org.springframework.context.annotation.Primary;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import it.cs.unicam.hackhub.domain.hackathon.model.Hackathon;
import it.cs.unicam.hackhub.domain.hackathon.model.Report;
import it.cs.unicam.hackhub.domain.hackathon.repository.HackathonRepository;
import it.cs.unicam.hackhub.domain.hackathon.repository.ReportRepository;
import it.cs.unicam.hackhub.domain.staff.model.Staff;
import it.cs.unicam.hackhub.domain.staff.repository.StaffRepository;
import it.cs.unicam.hackhub.domain.team.model.Team;
import it.cs.unicam.hackhub.domain.team.repository.TeamRepository;

/**
 * Default implementation of {@link ReportHandler}.
 */
@Service
@Primary
@AllArgsConstructor
public class ReportHandlerImp implements ReportHandler {

    private final ReportRepository reportRepository;
    private final HackathonRepository hackathonRepository;
    private final TeamRepository teamRepository;
    private final StaffRepository staffRepository;

    @Override
    public String reportTeam(String mentorEmail, Long hackathonId, String teamName, String description) {
        if (description == null || description.isBlank()) {
            throw new IllegalArgumentException("Report description cannot be empty");
        }

        Hackathon hackathon = hackathonRepository.findById(hackathonId)
                .orElseThrow(() -> new IllegalArgumentException("Hackathon not found"));

        if (!hackathon.isMentor(mentorEmail)) {
            throw new AccessDeniedException("Access denied");
        }

        Team team = teamRepository.findById(teamName)
                .orElseThrow(() -> new IllegalArgumentException("Team not found"));

        if (!hackathon.hasTeam(team)) {
            throw new IllegalArgumentException("Team is not participating in this hackathon");
        }

        Report report = hackathon.buildReport(mentorEmail, team, description);
        reportRepository.save(report);

        return "Report submitted for team " + teamName;
    }

    @Override
    public String handleReport(String organizerEmail, Long reportId, boolean accepted) {
        Report report = reportRepository.findById(reportId)
                .orElseThrow(() -> new IllegalArgumentException("Report not found"));

        Hackathon hackathon = report.getHackathon();
        if (!hackathon.isOrganizer(organizerEmail)) {
            throw new AccessDeniedException("Access denied");
        }

        Staff organizer = staffRepository.findById(organizerEmail)
                .orElseThrow(() -> new IllegalArgumentException("Organizer not found"));

        if (accepted) {
            report.accept(organizer);
            hackathon.removeTeam(report.getTeam());
            hackathonRepository.save(hackathon);
            reportRepository.save(report);
            return "Report accepted and team removed from hackathon";
        } else {
            report.reject(organizer);
            reportRepository.save(report);
            return "Report rejected";
        }
    }
}