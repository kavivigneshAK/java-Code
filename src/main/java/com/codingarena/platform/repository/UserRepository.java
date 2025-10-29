package com.codingarena.platform.repository;

import com.codingarena.platform.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

    // Custom query method for Spring Security to find a user by username
    Optional<User> findByUsername(String username);
}