package com.travelplanner.exception;

public class EmailGiaRegistrataException extends RuntimeException {

    public EmailGiaRegistrataException() {
        super("Questa email è già registrata.");
    }
}