package com.loiane.spring_rag;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.List;

@Repository
public interface UserRepository
        extends JpaRepository<User, Long> {

    // Find user by email
    Optional<User> findByEmail(String email);

    // Check if email already exists
    boolean existsByEmail(String email);

    // Count enabled users
    long countByEnabledTrue();

    // Count disabled users
    long countByEnabledFalse();

    // Count users by role
    long countByRole(Role role);

    // Get all users by registration date
    List<User> findAllByOrderByCreatedAtDesc();

    // Get enabled users
    List<User> findByEnabledTrue();

    // Get disabled users
    List<User> findByEnabledFalse();

}