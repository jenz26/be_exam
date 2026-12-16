package com.travelplanner.dto;

public record TransportResponse(
        Long id,
        String nome,
        String mezzo,
        Long tripId
) {
}