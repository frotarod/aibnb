package com.aibnb.airbnb.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.aibnb.airbnb.domain.Property;
import com.aibnb.airbnb.domain.Reservation;
import com.aibnb.airbnb.dto.ReservationCalendarEntry;
import com.aibnb.airbnb.dto.ReservationRequest;
import com.aibnb.airbnb.repository.ReservationRepository;

import lombok.RequiredArgsConstructor;

@Service
@Transactional
@RequiredArgsConstructor
public class ReservationService {
	private final ReservationRepository reservationRepository;
	private final PropertyService propertyService;

	public Reservation createReservation(Long propertyId, ReservationRequest request) {
		validateDates(request);
		Property property = propertyService.getProperty(propertyId);
		validateAvailability(property, request.startDate(), request.endDate());
		validateOverlaps(propertyId, request.startDate(), request.endDate());

		Reservation reservation = Reservation.builder()
				.property(property)
				.guestName(request.guestName())
				.startDate(request.startDate())
				.endDate(request.endDate())
				.build();

		return reservationRepository.save(reservation);
	}

	public List<Reservation> getReservationsForProperty(Long propertyId) {
		propertyService.getProperty(propertyId);
		return reservationRepository.findByPropertyId(propertyId);
	}

	public List<ReservationCalendarEntry> getReservationCalendar(Long propertyId, int year) {
		LocalDate startOfYear = LocalDate.of(year, 1, 1);
		LocalDate endOfYear = LocalDate.of(year, 12, 31);

		return getReservationsForProperty(propertyId).stream()
				.filter(reservation -> !reservation.getEndDate().isBefore(startOfYear)
						&& !reservation.getStartDate().isAfter(endOfYear))
				.map(reservation -> new ReservationCalendarEntry(reservation.getStartDate(),
						reservation.getEndDate(), reservation.getGuestName()))
				.toList();
	}

	private void validateDates(ReservationRequest request) {
		if (request.startDate().isAfter(request.endDate())) {
			throw new IllegalArgumentException("Reserva deve terminar depois de começar.");
		}
	}

	private void validateAvailability(Property property, LocalDate startDate, LocalDate endDate) {
		if (property.getAvailabilityStart() != null && startDate.isBefore(property.getAvailabilityStart())) {
			throw new IllegalArgumentException("Data de início fora da disponibilidade do imóvel.");
		}
		if (property.getAvailabilityEnd() != null && endDate.isAfter(property.getAvailabilityEnd())) {
			throw new IllegalArgumentException("Data de término fora da disponibilidade do imóvel.");
		}
	}

	private void validateOverlaps(Long propertyId, LocalDate startDate, LocalDate endDate) {
		var overlapped = reservationRepository.findByPropertyIdAndStartDateLessThanEqualAndEndDateGreaterThanEqual(
				propertyId, endDate, startDate);
		if (!overlapped.isEmpty()) {
			throw new IllegalStateException("Já existe uma reserva nesse período.");
		}
	}
}
