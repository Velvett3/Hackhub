package it.cs.unicam.hackhub.presentation.dto.request;

import java.time.LocalDate;
import java.time.LocalTime;

/**
 * REST request payload for submitting a new support call request from a team leader to a mentor.
 */
public record CreateSupportRequest(
        Long hackathonId,
        String mentorEmail,
        LocalDate date,
        LocalTime startTime,
        LocalTime endTime
) {
}