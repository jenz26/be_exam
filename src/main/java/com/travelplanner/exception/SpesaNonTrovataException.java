package com.travelplanner.exception;

public class SpesaNonTrovataException extends RuntimeException {

    public SpesaNonTrovataException(Long id, Long tripId) {
        super("Spesa con ID " + id
                + " non trovata nel viaggio " + tripId);
    }
}