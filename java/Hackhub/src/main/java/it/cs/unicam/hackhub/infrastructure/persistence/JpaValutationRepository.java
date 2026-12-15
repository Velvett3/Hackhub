package unicam.hackhub.infrastructure.persistence;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import unicam.hackhub.domain.hackathon.model.Valuation;
import unicam.hackhub.domain.hackathon.repository.ValuationRepository;

/**
 * Spring Data JPA implementation of {@link ValuationRepository}.
 */
@Repository
public interface JpaValuationRepository extends JpaRepository<Valuation, Long>, ValuationRepository {
}