package it.cs.unicam.hackhub.domain.hackathon.repository;

import it.cs.unicam.hackhub.domain.hackathon.model.Submission;
import it.cs.unicam.hackhub.domain.utils.repository.Find;
import it.cs.unicam.hackhub.domain.utils.repository.Save;

public interface SubmissionRepository extends Find<Submission, Long>, Save<Submission> {
}
