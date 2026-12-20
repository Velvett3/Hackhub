package it.cs.unicam.hackhub.domain.user.repository;

import it.cs.unicam.hackhub.domain.user.model.User;
import it.cs.unicam.hackhub.domain.utils.repository.Delete;
import it.cs.unicam.hackhub.domain.utils.repository.Find;
import it.cs.unicam.hackhub.domain.utils.repository.Save;

public interface UserRepository extends
        Save<User>, Find<User, String>, Delete<User> {
}
