package com.travelplanner.exception;

public class DestinazioneNonTrovataException extends RuntimeException {

    public DestinazioneNonTrovataException(Long id, Long tripId) {
        super("Destinazione con ID " + id
                + " non trovata nel viaggio " + tripId);
    }
}