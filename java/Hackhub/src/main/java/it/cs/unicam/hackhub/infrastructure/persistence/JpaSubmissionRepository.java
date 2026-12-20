package it.cs.unicam.hackhub.infrastructure.persistence;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import it.cs.unicam.hackhub.domain.hackathon.model.Submission;
import it.cs.unicam.hackhub.domain.hackathon.repository.SubmissionRepository;

/**
 * Spring Data JPA implementation of {@link SubmissionRepository}.
 */
@Repository
public interface JpaSubmissionRepository extends JpaRepository<Submission, Long>, SubmissionRepository {
}