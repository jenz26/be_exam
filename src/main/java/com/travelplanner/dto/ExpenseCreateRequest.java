package com.travelplanner.dto;

import jakarta.validation.constraints.Size;

import java.math.BigDecimal;
import java.time.LocalDate;

public record ExpenseCreateRequest(
        @Size(max = 255, message = "Massimo 255 caratteri.") String descrizione,
        BigDecimal importo,
        LocalDate data
) {
}