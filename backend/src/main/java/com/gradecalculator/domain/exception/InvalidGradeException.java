package com.gradecalculator.domain.exception;

/**
 * Domain Exception - Invalid Grade
 * Excepción cuando una calificación no cumple las reglas de negocio
 */
public class InvalidGradeException extends RuntimeException {
    
    public InvalidGradeException(String message) {
        super(message);
    }
    
    public InvalidGradeException(String message, Throwable cause) {
        super(message, cause);
    }
}
