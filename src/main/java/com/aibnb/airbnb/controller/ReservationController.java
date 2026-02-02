package com.aibnb.airbnb.controller;

import java.time.Year;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.aibnb.airbnb.domain.Reservation;
import com.aibnb.airbnb.dto.ReservationCalendarEntry;
import com.aibnb.airbnb.dto.ReservationRequest;
import com.aibnb.airbnb.service.ReservationService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/properties")
@RequiredArgsConstructor
public class ReservationController {
	private final ReservationService reservationService;

	@PostMapping("/{propertyId}/reservations")
	@ResponseStatus(HttpStatus.CREATED)
	public Reservation createReservation(@PathVariable Long propertyId, @RequestBody ReservationRequest request) {
		return reservationService.createReservation(propertyId, request);
	}

	@GetMapping("/{propertyId}/reservations")
	public List<Reservation> listReservations(@PathVariable Long propertyId) {
		return reservationService.getReservationsForProperty(propertyId);
	}

	@GetMapping("/{propertyId}/calendar")
	public List<ReservationCalendarEntry> calendar(@PathVariable Long propertyId,
			@RequestParam(required = false) Integer year) {
		int targetYear = year != null ? year : Year.now().getValue();
		return reservationService.getReservationCalendar(propertyId, targetYear);
	}
}
