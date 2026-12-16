package com.travelplanner.exception;

public class CloudinaryNonConfiguratoException extends RuntimeException {
    public CloudinaryNonConfiguratoException() {
        super("Il servizio foto non è ancora configurato.");
    }
}
