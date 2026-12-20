package it.cs.unicam.hackhub.domain.staff.repository;

import it.cs.unicam.hackhub.domain.staff.model.Staff;
import it.cs.unicam.hackhub.domain.utils.repository.Find;
import it.cs.unicam.hackhub.domain.utils.repository.Save;

public interface StaffRepository extends
        Find<Staff, String>,
        Save<Staff> {
}
