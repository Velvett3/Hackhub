package it.cs.unicam.hackhub.presentation.dto.request;

/**
 * REST request payload for submitting a violation report against a participating team.
 */
public record ReportTeamRequest(
        Long hackathonId,
        String teamName,
        String description
) {
}