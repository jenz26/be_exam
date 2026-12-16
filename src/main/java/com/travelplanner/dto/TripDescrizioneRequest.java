package com.travelplanner.dto;

import jakarta.validation.constraints.Size;

public record TripDescrizioneRequest(@Size(max = 255, message = "Massimo 255 caratteri.") String descrizione) {
}
