package com.travelplanner.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

public record ExpenseResponse(
        Long id,
        String descrizione,
        BigDecimal importo,
        LocalDate data,
        Long tripId
) {
}