package it.cs.unicam.hackhub.infrastructure.persistence;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import it.cs.unicam.hackhub.domain.staff.model.Staff;
import it.cs.unicam.hackhub.domain.staff.repository.StaffRepository;

/**
 * Spring Data JPA implementation of {@link StaffRepository}.
 */
@Repository
public interface JpaStaffRepository extends JpaRepository<Staff, String>, StaffRepository {
}