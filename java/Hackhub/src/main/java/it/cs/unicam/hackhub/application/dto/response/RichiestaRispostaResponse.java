package it.cs.unicam.hackhub.application.dto.response;

import it.cs.unicam.hackhub.domain.utils.TimeRange;

import java.time.LocalDate;

public record RichiestaRispostaResponse(
        Long id,
        String team,
        Long hackathonId,
        String mentorEmail,
        String state,
        LocalDate date,
        TimeRange slot,
        String linkCall
) {
}