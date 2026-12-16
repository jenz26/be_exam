package com.travelplanner.dto;

public record DestinationResponse(
        Long id,
        String citta,
        String paese,
        Long tripId
) {
}