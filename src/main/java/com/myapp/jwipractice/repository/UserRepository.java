package com.myapp.jwipractice.repository;


import com.myapp.jwipractice.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);    // Line 10

    boolean existsByEmail(String email);
}
