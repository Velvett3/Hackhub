package it.cs.unicam.hackhub.infrastructure.persistence;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import it.cs.unicam.hackhub.domain.hackathon.model.Hackathon;
import it.cs.unicam.hackhub.domain.hackathon.repository.HackathonRepository;
import it.cs.unicam.hackhub.domain.team.model.Team;

import java.util.List;

/**
 * Spring Data JPA implementation of {@link HackathonRepository}.
 */
@Repository
public interface JpaHackathonRepository extends JpaRepository<Hackathon, Long>, HackathonRepository {

    @Override
    @Query("""
           SELECT CASE WHEN COUNT(h) > 0 THEN true ELSE false END
           FROM Hackathon h
           WHERE :team MEMBER OF h.teams
             AND h.status.currentState <> it.cs.unicam.hackhub.domain.hackathon.model.state.HackathonStatus$HackathonStateType.ENDED
           """)
    boolean inActiveHackathon(@Param("team") Team team);

    @Override
    @Query("""
           SELECT h FROM Hackathon h
           WHERE h.status.currentState <> unicam.hackhub.domain.hackathon.model.state.HackathonStatus$HackathonStateType.ENDED
           """)
    List<Hackathon> findPublicHackathons();

    @Override
    @Query("""
           SELECT h FROM Hackathon h
           JOIN h.teams t
           WHERE t.name = :teamName
           """)
    List<Hackathon> findAllByParticipatingTeam(@Param("teamName") String teamName);

    @Override
    @Query("""
           SELECT DISTINCT h FROM Hackathon h
           LEFT JOIN h.mentors m
           WHERE h.organizer.email = :staffEmail
              OR h.judge.email = :staffEmail
              OR m.email = :staffEmail
           """)
    List<Hackathon> findAllWhereIsStaff(@Param("staffEmail") String staffEmail);
}