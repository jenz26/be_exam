package com.travelplanner.exception;

public class AlloggioNonTrovatoException extends RuntimeException {

    public AlloggioNonTrovatoException(Long id, Long tripId) {
        super("Alloggio con ID " + id
                + " non trovato nel viaggio " + tripId);
    }
}