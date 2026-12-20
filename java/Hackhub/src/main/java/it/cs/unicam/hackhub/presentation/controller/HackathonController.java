package it.cs.unicam.hackhub.presentation.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.web.bind.annotation.*;
import it.cs.unicam.hackhub.application.dto.command.CreateHackathonCommand;
import it.cs.unicam.hackhub.application.dto.response.HackathonAssignedResponse;
import it.cs.unicam.hackhub.application.dto.response.HackathonResponse;
import it.cs.unicam.hackhub.application.hackathon.HackathonHandler;
import it.cs.unicam.hackhub.domain.utils.Period;
import it.cs.unicam.hackhub.presentation.dto.request.AddMentorsRequest;
import it.cs.unicam.hackhub.presentation.dto.request.CreateHackathonRequest;
import it.cs.unicam.hackhub.presentation.dto.request.DeclareWinnerRequest;

import java.security.Principal;
import java.util.List;
import java.util.Map;

/**
 * REST controller exposing endpoints for creating, querying, updating,
 * and concluding hackathons.
 */
@RestController
@RequestMapping("/api/hackathons")
public class HackathonController {

    private final HackathonHandler hackathonHandler;

    public HackathonController(HackathonHandler hackathonHandler) {
        this.hackathonHandler = hackathonHandler;
    }

    @PostMapping
    public ResponseEntity> createHackathon(@RequestBody CreateHackathonRequest request,
                                           Principal principal) {
        String organizerEmail = extractAuthenticatedEmail(principal);
        CreateHackathonCommand command = new CreateHackathonCommand(
                request.name(),
                request.location(),
                request.subscriptionDeadline(),
                new Period(request.startDate(), request.endDate()),
                request.maxTeamSize(),
                request.requirements(),
                request.prize(),
                organizerEmail,
                request.judgeEmail(),
                request.mentorsEmails() != null ? request.mentorsEmails() : List.of()
        );
        String message = hackathonHandler.createHackathon(command);
        return ResponseEntity.status(HttpStatus.CREATED).body(Map.of("message", message));
    }

    @GetMapping("/public")
    public ResponseEntity<List<HackathonResponse>> getPublicHackathons() {
        return ResponseEntity.ok(hackathonHandler.getPublicHackathons());
    }

    @GetMapping
    public ResponseEntity<List<HackathonResponse>> getAllHackathons() {
        return ResponseEntity.ok(hackathonHandler.getAllHackathons());
    }

    @GetMapping("/assigned")
    public ResponseEntity<List<AssignedHackathonResponse>> getAssignedHackathons(Principal principal) {
        String staffEmail = extractAuthenticatedEmail(principal);
        return ResponseEntity.ok(hackathonHandler.getAssignedHackathons(staffEmail));
    }

    @GetMapping("/participating")
    public ResponseEntity<List<HackathonResponse>> getParticipatingHackathons(Principal principal) {
        String userEmail = extractAuthenticatedEmail(principal);
        return ResponseEntity.ok(hackathonHandler.getParticipatingHackathons(userEmail));
    }

    @GetMapping("/{hackathonId}")
    public ResponseEntity<HackathonResponse> getHackathonDetails(@PathVariable Long hackathonId) {
        return ResponseEntity.ok(hackathonHandler.getHackathonDetails(hackathonId));
    }

    @PatchMapping("/{hackathonId}/mentors")
    public ResponseEntity> addMentors(@PathVariable Long hackathonId,
                                      @RequestBody AddMentorsRequest request,
                                      Principal principal) {
        String organizerEmail = extractAuthenticatedEmail(principal);
        String message = hackathonHandler.addMentors(
                organizerEmail,
                hackathonId,
                request.mentorsEmails() != null ? request.mentorsEmails() : List.of()
        );
        return ResponseEntity.ok(Map.of("message", message));
    }

    @PatchMapping("/{hackathonId}/winner")
    public ResponseEntity> declareWinner(@PathVariable Long hackathonId,
                                         @RequestBody DeclareWinnerRequest request,
                                         Principal principal) {
        String organizerEmail = extractAuthenticatedEmail(principal);
        String message = hackathonHandler.declareWinner(organizerEmail, hackathonId, request.teamName());
        return ResponseEntity.ok(Map.of("message", message));
    }

    private String extractAuthenticatedEmail(Principal principal) {
        if (principal == null || principal.getName() == null || principal.getName().isBlank()) {
            throw new AccessDeniedException("User must be authenticated.");
        }
        return principal.getName();
    }
}