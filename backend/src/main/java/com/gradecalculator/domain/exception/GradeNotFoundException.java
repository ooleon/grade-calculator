package com.gradecalculator.domain.exception;

/**
 * Domain Exception - Grade Not Found
 * Excepción de dominio cuando no se encuentra una calificación
 */
public class GradeNotFoundException extends RuntimeException {
    
    public GradeNotFoundException(String id) {
        super("Grade not found with id: " + id);
    }
    
    public GradeNotFoundException(String message, Throwable cause) {
        super(message, cause);
    }
}
