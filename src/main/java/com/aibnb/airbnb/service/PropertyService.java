package com.aibnb.airbnb.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.aibnb.airbnb.domain.Administrator;
import com.aibnb.airbnb.domain.Owner;
import com.aibnb.airbnb.domain.Property;
import com.aibnb.airbnb.repository.PropertyRepository;

import lombok.RequiredArgsConstructor;

@Service
@Transactional
@RequiredArgsConstructor
public class PropertyService {
	private final PropertyRepository propertyRepository;
	private final OwnerService ownerService;
	private final AdministratorService administratorService;

	public Property createProperty(Property property, Long ownerId, Long administratorId) {
		Owner owner = ownerService.getOwnerById(ownerId);
		Administrator administrator = administratorService.getAdministratorById(administratorId);
		property.setOwner(owner);
		property.setAdministrator(administrator);
		return propertyRepository.save(property);
	}

	public List<Property> listProperties() {
		return propertyRepository.findAll();
	}

	public Property getProperty(Long propertyId) {
		return propertyRepository.findById(propertyId)
				.orElseThrow(() -> new IllegalArgumentException("Property not found: " + propertyId));
	}
}
