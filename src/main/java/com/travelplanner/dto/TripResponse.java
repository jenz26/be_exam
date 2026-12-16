package com.travelplanner.dto;

import java.time.LocalDate;

public record TripResponse(
        Long id,
        String titolo,
        String descrizione,
        LocalDate dataInizio,
        LocalDate dataFine
) {
}
