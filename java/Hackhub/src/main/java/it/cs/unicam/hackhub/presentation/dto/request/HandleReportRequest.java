package it.cs.unicam.hackhub.presentation.dto.request;

/**
 * REST request payload for evaluating a pending violation report.
 */
public record HandleReportRequest(
        boolean accepted
) {
}