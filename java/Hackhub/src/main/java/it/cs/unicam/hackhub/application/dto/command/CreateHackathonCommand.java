package unicam.hackhub.application.dto.command;

import unicam.hackhub.domain.utils.Period;

import java.time.LocalDate;
import java.util.List;

/**
 * Application command encapsulating the data required to create a new hackathon.
 */
public record CreateHackathonCommand(
        String name,
        String location,
        LocalDate subscriptionDeadline,
        Period hackathonPeriod,
        int maxTeamSize,
        String requirements,
        Double prize,
        String organizerEmail,
        String judgeEmail,
        List<String> mentorsEmails
) {
}