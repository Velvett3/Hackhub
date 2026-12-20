package it.cs.unicam.hackhub.infrastructure.persistence;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import it.cs.unicam.hackhub.domain.support.model.SupportRequest;
import it.cs.unicam.hackhub.domain.support.repository.SupportRequestRepository;

import java.time.LocalDate;
import java.util.List;

/**
 * Spring Data JPA implementation of {@link SupportRequestRepository}.
 */
@Repository
public interface JpaSupportRequestRepository extends JpaRepository<SupportRequest, Long>, SupportRequestRepository {

    @Override
    @Query("SELECT sr FROM SupportRequest sr WHERE sr.mentor.email = :staffEmail")
    List<SupportRequest> findAllWhereIsStaff(@Param("staffEmail") String staffEmail);

    @Override
    @Query("SELECT sr FROM SupportRequest sr WHERE sr.mentor.email = :mentorEmail " +
            "AND sr.date = :date " +
            "AND sr.state IN (it.cs.unicam.hackhub.domain.support.model.RequestState.PENDING, " +
            "it.cs.unicam.hackhub.domain.support.model.RequestState.SCHEDULED)")
    List<SupportRequest> findAllBlockingRequests(@Param("mentorEmail") String mentorEmail,
                                                 @Param("date") LocalDate date);
}