package it.cs.unicam.hackhub.domain.support.repository;

import it.cs.unicam.hackhub.domain.support.model.SupportRequest;
import it.cs.unicam.hackhub.domain.utils.repository.Find;
import it.cs.unicam.hackhub.domain.utils.repository.FindWhereIsStaff;
import it.cs.unicam.hackhub.domain.utils.repository.Save;

import java.time.LocalDate;
import java.util.List;

public interface SupportRequestRepository extends
        Save<SupportRequest>,
        Find<SupportRequest, Long>,
        FindWhereIsStaff<SupportRequest> {

    List<SupportRequest> findAllBlockingRequests(String mentorEmail, LocalDate date);
}
