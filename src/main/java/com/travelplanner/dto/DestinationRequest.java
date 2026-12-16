package com.travelplanner.dto;

import jakarta.validation.constraints.Size;

public record DestinationRequest(
        @Size(max = 255, message = "Massimo 255 caratteri.") String citta,
        @Size(max = 255, message = "Massimo 255 caratteri.") String paese
) {
}