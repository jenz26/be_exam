package com.travelplanner.exception;

public class CaricamentoFotoException extends RuntimeException {
    public CaricamentoFotoException() {
        super("Il servizio esterno non ha completato il caricamento della foto. Riprova più tardi.");
    }
}
