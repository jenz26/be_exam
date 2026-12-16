package com.travelplanner.exception;

public class TrasportoNonTrovatoException extends RuntimeException {

    public TrasportoNonTrovatoException(Long id, Long tripId) {
        super("Trasporto con ID " + id
                + " non trovato nel viaggio " + tripId);
    }
}