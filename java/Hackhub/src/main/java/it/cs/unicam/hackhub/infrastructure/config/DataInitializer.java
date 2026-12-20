package it.cs.unicam.hackhub.infrastructure.config;

import it.cs.unicam.hackhub.domain.staff.model.Staff;
import it.cs.unicam.hackhub.domain.user.model.User;
import it.cs.unicam.hackhub.infrastructure.persistence.JpaStaffRepository;
import it.cs.unicam.hackhub.infrastructure.persistence.JpaUserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataInitializer {

    @Bean
    public CommandLineRunner initDatabase(JpaStaffRepository staffRepository,
                                          JpaUserRepository userRepository,
                                          PasswordEncoder passwordEncoder) {
        return args -> {
            String encodedPwd = passwordEncoder.encode("password123");

            // Staff accounts (Role.STAFF by default)
            if (!staffRepository.existsById("organizer@hackhub.it")) {
                staffRepository.save(new Staff("Marco Organizer", "organizer@hackhub.it", encodedPwd));
            }
            if (!staffRepository.existsById("judge@hackhub.it")) {
                staffRepository.save(new Staff("Giulia Judge", "judge@hackhub.it", encodedPwd));
            }
            if (!staffRepository.existsById("mentor1@hackhub.it")) {
                staffRepository.save(new Staff("Luca Mentor", "mentor1@hackhub.it", encodedPwd));
            }
            if (!staffRepository.existsById("mentor2@hackhub.it")) {
                staffRepository.save(new Staff("Sara Mentor", "mentor2@hackhub.it", encodedPwd));
            }

            // User accounts (Role.USER by default)
            if (!userRepository.existsById("alice@studenti.unicam.it")) {
                userRepository.save(new User("Alice Leader", "alice@studenti.unicam.it", encodedPwd));
            }
            if (!userRepository.existsById("bob@studenti.unicam.it")) {
                userRepository.save(new User("Bob Member", "bob@studenti.unicam.it", encodedPwd));
            }
        };
    }
}