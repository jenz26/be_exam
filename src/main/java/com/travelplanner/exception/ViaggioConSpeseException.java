package com.travelplanner.exception;

public class ViaggioConSpeseException extends RuntimeException {

    public ViaggioConSpeseException() {
        super("Prima di eliminare il viaggio, rimuovi le sue spese.");
    }
}