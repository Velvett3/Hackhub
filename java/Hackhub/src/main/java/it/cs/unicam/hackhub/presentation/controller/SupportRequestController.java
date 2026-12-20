package it.cs.unicam.hackhub.presentation.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.web.bind.annotation.*;
import it.cs.unicam.hackhub.application.hackathon.SupportRequestHandler;
import it.cs.unicam.hackhub.presentation.dto.request.CreateSupportRequest;
import it.cs.unicam.hackhub.presentation.dto.request.DeclineSupportRequest;

import java.security.Principal;
import java.util.Map;

/**
 * REST controller exposing endpoints for requesting, accepting, declining,
 * and cancelling mentor support calls.
 */
@RestController
@RequestMapping("/api/support-requests")
public class SupportRequestController {

    private final SupportRequestHandler supportRequestHandler;

    public SupportRequestController(SupportRequestHandler supportRequestHandler) {
        this.supportRequestHandler = supportRequestHandler;
    }

    @PostMapping
    public ResponseEntity requestSupport(@RequestBody CreateSupportRequest request,
                                          Principal principal) {
        String userEmail = extractAuthenticatedEmail(principal);
        String message = supportRequestHandler.requestSupport(
                userEmail,
                request.hackathonId(),
                request.mentorEmail(),
                request.date(),
                request.startTime(),
                request.endTime()
        );
        return ResponseEntity.status(HttpStatus.CREATED).body(Map.of("message", message));
    }

    @PatchMapping("/{requestId}/accept")
    public ResponseEntity acceptSupportRequest(@PathVariable Long requestId,
                                                Principal principal) {
        String mentorEmail = extractAuthenticatedEmail(principal);
        String callLink = supportRequestHandler.acceptSupportRequest(mentorEmail, requestId);
        return ResponseEntity.ok(Map.of("callLink", callLink));
    }

    @PatchMapping("/{requestId}/decline")
    public ResponseEntity declineSupportRequest(
            @PathVariable Long requestId,
            @RequestBody(required = false) DeclineSupportRequest request,
            Principal principal) {
        String mentorEmail = extractAuthenticatedEmail(principal);
        String message = supportRequestHandler.declineSupportRequest(
                mentorEmail,
                requestId,
                request != null ? request.proposedDate() : null,
                request != null ? request.proposedStartTime() : null,
                request != null ? request.proposedEndTime() : null
        );
        return ResponseEntity.ok(Map.of("message", message));
    }

    @PatchMapping("/{requestId}/cancel")
    public ResponseEntity cancelSupportRequest(@PathVariable Long requestId,
                                                Principal principal) {
        String userEmail = extractAuthenticatedEmail(principal);
        String message = supportRequestHandler.cancelSupportRequest(userEmail, requestId);
        return ResponseEntity.ok(Map.of("message", message));
    }

    private String extractAuthenticatedEmail(Principal principal) {
        if (principal == null || principal.getName() == null || principal.getName().isBlank()) {
            throw new AccessDeniedException("User must be authenticated.");
        }
        return principal.getName();
    }
}