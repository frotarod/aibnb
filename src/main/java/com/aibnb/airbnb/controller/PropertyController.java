package com.aibnb.airbnb.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.aibnb.airbnb.domain.Administrator;
import com.aibnb.airbnb.domain.Owner;
import com.aibnb.airbnb.domain.Property;
import com.aibnb.airbnb.dto.AdministratorRequest;
import com.aibnb.airbnb.dto.OwnerRequest;
import com.aibnb.airbnb.dto.PropertyRequest;
import com.aibnb.airbnb.service.AdministratorService;
import com.aibnb.airbnb.service.OwnerService;
import com.aibnb.airbnb.service.PropertyService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class PropertyController {
	private final OwnerService ownerService;
	private final AdministratorService administratorService;
	private final PropertyService propertyService;

	@PostMapping("/owners")
	@ResponseStatus(HttpStatus.CREATED)
	public Owner createOwner(@RequestBody OwnerRequest request) {
		Owner owner = Owner.builder()
				.name(request.name())
				.email(request.email())
				.phone(request.phone())
				.build();
		return ownerService.createOwner(owner);
	}

	@PostMapping("/administrators")
	@ResponseStatus(HttpStatus.CREATED)
	public Administrator createAdministrator(@RequestBody AdministratorRequest request) {
		Administrator administrator = Administrator.builder()
				.name(request.name())
				.email(request.email())
				.phone(request.phone())
				.build();
		return administratorService.createAdministrator(administrator);
	}

	@PostMapping("/properties")
	@ResponseStatus(HttpStatus.CREATED)
	public Property createProperty(@RequestBody PropertyRequest request) {
		Property property = Property.builder()
				.title(request.title())
				.description(request.description())
				.street(request.street())
				.city(request.city())
				.state(request.state())
				.zipCode(request.zipCode())
				.availabilityStart(request.availabilityStart())
				.availabilityEnd(request.availabilityEnd())
				.build();
		return propertyService.createProperty(property, request.ownerId(), request.administratorId());
	}

	@GetMapping("/properties")
	public List<Property> listProperties() {
		return propertyService.listProperties();
	}
}
