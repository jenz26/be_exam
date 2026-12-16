package com.travelplanner.dto;

import jakarta.validation.constraints.Size;

public record ExcursionCreateRequest(
        @Size(max = 255, message = "Massimo 255 caratteri.") String nome,
        Integer durataMinuti
) {
}