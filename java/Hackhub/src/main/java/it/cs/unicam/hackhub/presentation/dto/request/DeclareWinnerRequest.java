package it.cs.unicam.hackhub.presentation.dto.request;

/**
 * REST request payload for declaring the winning team of an hackathon.
 */
public record DeclareWinnerRequest(
        String teamName
) {
}