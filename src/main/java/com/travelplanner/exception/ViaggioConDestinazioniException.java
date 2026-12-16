package com.travelplanner.exception;

public class ViaggioConDestinazioniException extends RuntimeException {

    public ViaggioConDestinazioniException() {
        super("Prima di eliminare il viaggio, rimuovi le sue destinazioni.");
    }
}