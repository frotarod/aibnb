package com.aibnb.airbnb.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.aibnb.airbnb.domain.Reservation;

public interface ReservationRepository extends JpaRepository<Reservation, Long> {
	List<Reservation> findByPropertyId(Long propertyId);

	List<Reservation> findByPropertyIdAndStartDateLessThanEqualAndEndDateGreaterThanEqual(Long propertyId,
			LocalDate endDate, LocalDate startDate);
}
