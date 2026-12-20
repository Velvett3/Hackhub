package it.cs.unicam.hackhub.presentation.dto.request;

import java.time.LocalDate;
import java.util.List;

/**
 * REST request payload for creating a new hackathon.
 */
public record CreateHackathonRequest(
        String name,
        String location,
        LocalDate subscriptionDeadline,
        LocalDate startDate,
        LocalDate endDate,
        int maxTeamSize,
        String requirements,
        Double prize,
        String judgeEmail,
        List<String> mentorsEmails
) {
}