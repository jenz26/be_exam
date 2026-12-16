package com.travelplanner.exception;

public class ViaggioConAttivitaException extends RuntimeException {

    public ViaggioConAttivitaException() {
        super("Prima di eliminare il viaggio, rimuovi le sue attività.");
    }
}