package com.travelplanner.dto;

public record ExcursionResponse(
        Long id,
        String nome,
        Integer durataMinuti,
        Long tripId
) {
}