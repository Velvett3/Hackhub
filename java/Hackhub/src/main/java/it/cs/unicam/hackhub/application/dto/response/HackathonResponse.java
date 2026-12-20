package it.cs.unicam.hackhub.application.dto.response;

import it.cs.unicam.hackhub.domain.hackathon.model.state.HackathonStatus;
import it.cs.unicam.hackhub.domain.utils.Period;

import java.time.LocalDate;
import java.util.List;

/**
 * Response DTO containing public and detailed information about an hackathon.
 */
public record HackathonResponse(
        Long id,
        String name,
        LocalDate subscriptionDeadline,
        Period hackathonPeriod,
        HackathonStatus.HackathonStateType state,
        int maxTeamSize,
        String requirements,
        Double prize,
        String location,
        String organizer,
        String judge,
        List<String> mentors,
        List<String> teams,
        String teamWinner
) {
}