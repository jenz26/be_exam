package com.travelplanner.dto;

public record LoginResponse(
        String token,
        String tipo,
        long scadenzaSecondi
) {
}