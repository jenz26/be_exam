package com.travelplanner.dto;

import jakarta.validation.constraints.Size;

public record TripUpdateRequest (@Size(max = 255, message = "Massimo 255 caratteri.") String titolo) {
}
