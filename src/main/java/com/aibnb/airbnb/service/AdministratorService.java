package com.aibnb.airbnb.service;

import jakarta.persistence.EntityNotFoundException;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.aibnb.airbnb.domain.Administrator;
import com.aibnb.airbnb.repository.AdministratorRepository;

import lombok.RequiredArgsConstructor;

@Service
@Transactional
@RequiredArgsConstructor
public class AdministratorService {
	private final AdministratorRepository administratorRepository;

	public Administrator createAdministrator(Administrator administrator) {
		return administratorRepository.save(administrator);
	}

	public Administrator getAdministratorById(Long administratorId) {
		return administratorRepository.findById(administratorId)
				.orElseThrow(() -> new EntityNotFoundException("Administrator not found: " + administratorId));
	}
}
