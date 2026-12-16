package com.travelplanner.dto;

import jakarta.validation.constraints.Size;

public record TransportCreateRequest(@Size(max = 255, message = "Massimo 255 caratteri.") String nome, @Size(max = 255, message = "Massimo 255 caratteri.") String mezzo) {
}