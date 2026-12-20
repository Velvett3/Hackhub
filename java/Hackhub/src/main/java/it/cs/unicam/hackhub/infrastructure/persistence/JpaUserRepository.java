package it.cs.unicam.hackhub.infrastructure.persistence;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import it.cs.unicam.hackhub.domain.user.model.User;
import it.cs.unicam.hackhub.domain.user.repository.UserRepository;

/**
 * Spring Data JPA implementation of {@link UserRepository}.
 */
@Repository
public interface JpaUserRepository extends JpaRepository<User, String>, UserRepository {
}