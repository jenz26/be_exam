package com.travelplanner.dto;

import java.math.BigDecimal;

public record ExpenseTotalResponse(
        Long tripId,
        BigDecimal totale,
        String valuta
) {
}