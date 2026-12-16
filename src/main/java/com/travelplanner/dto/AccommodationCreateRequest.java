package com.travelplanner.dto;

import jakarta.validation.constraints.Size;

import java.time.LocalDate;

public record AccommodationCreateRequest(
        @Size(max = 255, message = "Massimo 255 caratteri.") String nome,
        @Size(max = 255, message = "Massimo 255 caratteri.") String struttura,
        LocalDate checkIn,
        LocalDate checkOut
) {
}