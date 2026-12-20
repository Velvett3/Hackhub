package it.cs.unicam.hackhub.infrastructure.persistence;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import it.cs.unicam.hackhub.domain.team.model.Team;
import it.cs.unicam.hackhub.domain.team.repository.TeamRepository;

/**
 * Spring Data JPA implementation of {@link TeamRepository}.
 */
@Repository
public interface JpaTeamRepository extends JpaRepository<Team, String>, TeamRepository {
}