package it.cs.unicam.hackhub.application.dto.command;

import java.time.LocalDate;
import java.util.List;

public record CreaHackathonCommand(
        String nome,
        String regolamento,
        String luogo,
        double premioInDenaro,
        int dimensioneTeam,
        LocalDate deadLineIscrizione,
        String emailOrganizzatore,
        List<String> emailGiudici,
        List<String> emailMentori
){}
