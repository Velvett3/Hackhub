package it.cs.unicam.hackhub.presentation.controller;

import it.cs.unicam.hackhub.application.dto.response.InvitoResponse;
import it.cs.unicam.hackhub.application.invitation.InvitationHandler;
import it.cs.unicam.hackhub.presentation.dto.request.InviteUserRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;
import java.util.Map;

/**
 * REST controller exposing endpoints for sending, listing, accepting,
 * and declining team invitations.
 */
@RestController
@RequestMapping("/api/invitations")
public class InvitationController {

    private final InvitationHandler invitationHandler;

    public InvitationController(InvitationHandler invitationHandler) {
        this.invitationHandler = invitationHandler;
    }

    @PostMapping
    public ResponseEntity inviteUser(@RequestBody InviteUserRequest request,
                                      Principal principal) {
        extractAuthenticatedEmail(principal);
        String message = invitationHandler.inviteUser(request.userEmail(), request.teamName());
        return ResponseEntity.status(HttpStatus.CREATED).body(Map.of("message", message));
    }

    @GetMapping
    public ResponseEntity<List<InvitoResponse>> getInvitations(Principal principal) {
        String userEmail = extractAuthenticatedEmail(principal);
        return ResponseEntity.ok(invitationHandler.getInvitations(userEmail));
    }

    @PatchMapping("/{teamName}/accept")
    public ResponseEntity acceptInvitation(@PathVariable String teamName,
                                            Principal principal) {
        String userEmail = extractAuthenticatedEmail(principal);
        String message = invitationHandler.acceptInvitation(userEmail, teamName);
        return ResponseEntity.ok(Map.of("message", message));
    }

    @PatchMapping("/{teamName}/decline")
    public ResponseEntity declineInvitation(@PathVariable String teamName,
                                             Principal principal) {
        String userEmail = extractAuthenticatedEmail(principal);
        String message = invitationHandler.declineInvitation(userEmail, teamName);
        return ResponseEntity.ok(Map.of("message", message));
    }

    private String extractAuthenticatedEmail(Principal principal) {
        if (principal == null || principal.getName() == null || principal.getName().isBlank()) {
            throw new AccessDeniedException("User must be authenticated.");
        }
        return principal.getName();
    }
}