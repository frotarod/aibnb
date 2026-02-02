package com.aibnb.airbnb.dto;

import java.time.LocalDate;

public record ReservationRequest(LocalDate startDate, LocalDate endDate, String guestName) {
}
