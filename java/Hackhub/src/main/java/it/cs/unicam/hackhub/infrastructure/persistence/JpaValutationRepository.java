package it.cs.unicam.hackhub.infrastructure.persistence;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import it.cs.unicam.hackhub.domain.hackathon.model.Valuation;
import it.cs.unicam.hackhub.domain.hackathon.repository.ValuationRepository;

/**
 * Spring Data JPA implementation of {@link ValuationRepository}.
 */
@Repository
public interface JpaValutationRepository extends JpaRepository<Valuation, Long>, ValuationRepository {
}