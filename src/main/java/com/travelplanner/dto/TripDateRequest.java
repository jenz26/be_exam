package com.travelplanner.dto;
import java.time.LocalDate;

public record TripDateRequest(LocalDate dataInizio, LocalDate dataFine) {
}
