package it.cs.unicam.hackhub.application.dto.response;

import java.time.LocalDate;

public record InvitoResponse(
        LocalDate date,
        String teamName,
        String invitedUser
) {
}