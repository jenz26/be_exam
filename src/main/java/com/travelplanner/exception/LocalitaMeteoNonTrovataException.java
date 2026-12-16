package com.travelplanner.exception;

public class LocalitaMeteoNonTrovataException extends RuntimeException {
    public LocalitaMeteoNonTrovataException() {
        super("Località non individuata da Open-Meteo: verifica città e paese della destinazione.");
    }
}
