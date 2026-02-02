package com.aibnb.airbnb.dto;

import java.time.LocalDate;

public record ReservationCalendarEntry(LocalDate startDate, LocalDate endDate, String guestName) {
}
