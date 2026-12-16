package com.travelplanner.exception;

public class EscursioneNonTrovataException extends RuntimeException {

    public EscursioneNonTrovataException(Long id, Long tripId) {
        super("Escursione con ID " + id
                + " non trovata nel viaggio " + tripId);
    }
}