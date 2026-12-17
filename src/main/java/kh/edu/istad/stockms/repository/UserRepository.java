package kh.edu.istad.stockms.repository;

import kh.edu.istad.stockms.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface UserRepository extends JpaRepository<User, UUID> {
    // boolean existsByUsername(String username);


    Optional<User> findByUsername(String username);

    Optional<User> findByUsernameAndIsActive(String username, boolean isActive);
}
