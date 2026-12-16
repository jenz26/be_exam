package com.travelplanner.exception;

public class ServizioMeteoException extends RuntimeException {
    public ServizioMeteoException() {
        super("Le previsioni non sono al momento disponibili. Riprova più tardi.");
    }
}
