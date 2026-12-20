package it.cs.unicam.hackhub.domain.hackathon.repository;

import it.cs.unicam.hackhub.domain.hackathon.model.Report;
import it.cs.unicam.hackhub.domain.utils.repository.Find;
import it.cs.unicam.hackhub.domain.utils.repository.FindWhereIsStaff;
import it.cs.unicam.hackhub.domain.utils.repository.Save;

public interface ReportRepository extends
        Find<Report, Long>, Save<Report>, FindWhereIsStaff<Report> {
}
