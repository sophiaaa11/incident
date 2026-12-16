package com.waso.incident.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.waso.incident.entity.model.User;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);
    Optional<User> findById(Long id);
    // repository/UserRepository.java : ajoutez cette méthode
    boolean existsByEmail(String email);

}
