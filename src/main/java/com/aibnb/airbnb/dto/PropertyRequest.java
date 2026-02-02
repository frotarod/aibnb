package com.aibnb.airbnb.dto;

import java.time.LocalDate;

public record PropertyRequest(String title, String description, String street, String city, String state,
		String zipCode, LocalDate availabilityStart, LocalDate availabilityEnd, Long ownerId, Long administratorId) {
}
