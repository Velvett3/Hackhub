package it.cs.unicam.hackhub.infrastructure.persistence;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import it.cs.unicam.hackhub.domain.hackathon.model.Report;
import it.cs.unicam.hackhub.domain.hackathon.repository.ReportRepository;

import java.util.List;

/**
 * Spring Data JPA implementation of {@link ReportRepository}.
 */
@Repository
public interface JpaReportRepository extends JpaRepository<Report, Long>, ReportRepository {

    @Override
    @Query("SELECT r FROM Report r LEFT JOIN r.mentor m LEFT JOIN r.organizer o " +
            "WHERE m.email = :staffEmail OR o.email = :staffEmail")
    List<Report> findAllWhereIsStaff(@Param("staffEmail") String staffEmail);
}