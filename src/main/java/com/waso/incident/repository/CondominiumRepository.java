package com.waso.incident.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.waso.incident.entity.model.Condominium;

public interface CondominiumRepository extends JpaRepository<Condominium, Long> {}
