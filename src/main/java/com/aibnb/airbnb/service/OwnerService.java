package com.aibnb.airbnb.service;

import jakarta.persistence.EntityNotFoundException;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.aibnb.airbnb.domain.Owner;
import com.aibnb.airbnb.repository.OwnerRepository;

import lombok.RequiredArgsConstructor;

@Service
@Transactional
@RequiredArgsConstructor
public class OwnerService {
	private final OwnerRepository ownerRepository;

	public Owner createOwner(Owner owner) {
		return ownerRepository.save(owner);
	}

	public Owner getOwnerById(Long ownerId) {
		return ownerRepository.findById(ownerId)
				.orElseThrow(() -> new EntityNotFoundException("Owner not found: " + ownerId));
	}
}
