package it.cs.unicam.hackhub.domain.invitation.repository;

import it.cs.unicam.hackhub.domain.invitation.domain.Invitation;
import it.cs.unicam.hackhub.domain.invitation.domain.InvitationId;
import it.cs.unicam.hackhub.domain.utils.repository.Delete;
import it.cs.unicam.hackhub.domain.utils.repository.Find;
import it.cs.unicam.hackhub.domain.utils.repository.Save;

import java.util.List;

public interface InvitationRepository extends
        Save<Invitation>,
        Find<Invitation, InvitationId>,
        Delete<Invitation> {

    boolean existsById(InvitationId id);
    List<Invitation> findAll(String userId);
}
