package com.waso.incident.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.waso.incident.entity.model.Incident;

public interface IncidentRepository extends JpaRepository<Incident, Long> {
    Optional<Incident> findById(Long id);
    List<Incident> findAll();
    List<Incident> findByManagerId(Long managerId);

    List<Incident> findByOwnerId(Long reporterId);
}
