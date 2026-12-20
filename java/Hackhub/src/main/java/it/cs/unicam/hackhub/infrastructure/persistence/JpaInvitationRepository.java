package it.cs.unicam.hackhub.infrastructure.persistence;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import it.cs.unicam.hackhub.domain.invitation.domain.Invitation;
import it.cs.unicam.hackhub.domain.invitation.domain.InvitationId;
import it.cs.unicam.hackhub.domain.invitation.repository.InvitationRepository;

import java.util.List;

/**
 * Spring Data JPA implementation of {@link InvitationRepository}.
 */
@Repository
public interface JpaInvitationRepository extends JpaRepository<Invitation, InvitationId>, InvitationRepository {

    @Override
    @Query("SELECT i FROM Invitation i WHERE i.id.receiver.email = :userId")
    List<Invitation> findAll(@Param("userId") String userId);
}