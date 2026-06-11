package com.kwiz.exception;

/**
 * TODO 3.4: Exception levée lors d'une tentative de triche détectée
 */
public class CheatingAttemptException extends RuntimeException {
    
    public CheatingAttemptException(String message) {
        super(message);
    }

    public CheatingAttemptException(String message, Throwable cause) {
        super(message, cause);
    }
}
