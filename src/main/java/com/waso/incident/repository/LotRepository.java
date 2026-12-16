package com.waso.incident.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.waso.incident.entity.model.Lot;

public interface LotRepository extends JpaRepository<Lot, Long> {}
