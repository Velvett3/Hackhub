package it.cs.unicam.hackhub.domain.team.repository;

import it.cs.unicam.hackhub.domain.team.model.Team;
import it.cs.unicam.hackhub.domain.utils.repository.Find;
import it.cs.unicam.hackhub.domain.utils.repository.Save;

public interface TeamRepository extends
        Save<Team>, Find<Team, String> {
}
