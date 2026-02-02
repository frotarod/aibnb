package com.aibnb.airbnb.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.aibnb.airbnb.domain.Owner;

public interface OwnerRepository extends JpaRepository<Owner, Long> {
}
