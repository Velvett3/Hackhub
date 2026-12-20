package it.cs.unicam.hackhub.application.dto.command;

public record SottomissioneCommand(
        String emailUtente,
        Long hackathonID,
        String url
){}