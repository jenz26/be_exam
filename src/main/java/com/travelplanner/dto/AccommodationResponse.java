package com.travelplanner.dto;

import java.time.LocalDate;

public record AccommodationResponse(
        Long id,
        String nome,
        String struttura,
        LocalDate checkIn,
        LocalDate checkOut,
        Long tripId
) {
}