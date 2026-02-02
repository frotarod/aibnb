package com.aibnb.airbnb.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.aibnb.airbnb.domain.Property;

public interface PropertyRepository extends JpaRepository<Property, Long> {
}
