package com.travelplanner.dto;

import java.time.LocalDate;

public record GiornoMeteoResponse(
        LocalDate data,
        Double temperaturaMinCelsius,
        Double temperaturaMaxCelsius,
        Double precipitazioniMm
) {
}
