package com.aibnb.airbnb.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.aibnb.airbnb.domain.Administrator;

public interface AdministratorRepository extends JpaRepository<Administrator, Long> {
}
