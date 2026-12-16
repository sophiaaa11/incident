package com.waso.incident.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.waso.incident.entity.model.Address;

public interface AddressRepository extends JpaRepository<Address, Long> {


}
