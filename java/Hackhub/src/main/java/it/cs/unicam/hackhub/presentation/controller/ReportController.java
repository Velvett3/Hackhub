package unicam.hackhub.presentation.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.web.bind.annotation.*;
import unicam.hackhub.application.hackathon.ReportHandler;
import unicam.hackhub.presentation.dto.request.HandleReportRequest;
import unicam.hackhub.presentation.dto.request.ReportTeamRequest;

import java.security.Principal;
import java.util.Map;

/**
 * REST controller exposing endpoints for submitting and evaluating team violation reports.
 */
@RestController
@RequestMapping("/api/reports")
public class ReportController {

    private final ReportHandler reportHandler;

    public ReportController(ReportHandler reportHandler) {
        this.reportHandler = reportHandler;
    }

    @PostMapping
    public ResponseEntity> reportTeam(@RequestBody ReportTeamRequest request,
                                      Principal principal) {
        String mentorEmail = extractAuthenticatedEmail(principal);
        String message = reportHandler.reportTeam(
                mentorEmail,
                request.hackathonId(),
                request.teamName(),
                request.description()
        );
        return ResponseEntity.status(HttpStatus.CREATED).body(Map.of("message", message));
    }

    @PatchMapping("/{reportId}")
    public ResponseEntity> handleReport(@PathVariable Long reportId,
                                        @RequestBody HandleReportRequest request,
                                        Principal principal) {
        String organizerEmail = extractAuthenticatedEmail(principal);
        String message = reportHandler.handleReport(
                organizerEmail,
                reportId,
                request.accepted()
        );
        return ResponseEntity.ok(Map.of("message", message));
    }

    private String extractAuthenticatedEmail(Principal principal) {
        if (principal == null || principal.getName() == null || principal.getName().isBlank()) {
            throw new AccessDeniedException("User must be authenticated.");
        }
        return principal.getName();
    }
}