package it.cs.unicam.hackhub.domain.hackathon.repository;

import it.cs.unicam.hackhub.domain.hackathon.model.Hackathon;
import it.cs.unicam.hackhub.domain.team.model.Team;
import it.cs.unicam.hackhub.domain.utils.repository.Find;
import it.cs.unicam.hackhub.domain.utils.repository.FindWhereIsStaff;
import it.cs.unicam.hackhub.domain.utils.repository.Save;

import java.util.List;

public interface HackathonRepository extends
        Find<Hackathon, Long>, Save<Hackathon>, FindWhereIsStaff<Hackathon> {

    boolean inActiveHackathon(Team team);
    List<Hackathon> findPublicHackathons();
    List<Hackathon> findAllByParticipatingTeam(String teamName);
}
