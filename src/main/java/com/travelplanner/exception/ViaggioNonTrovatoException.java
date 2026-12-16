package com.travelplanner.exception;

public class ViaggioNonTrovatoException extends RuntimeException{

    public ViaggioNonTrovatoException(Long id) {
        super("Viaggio con ID " + id + " non trovato");
    }
}
