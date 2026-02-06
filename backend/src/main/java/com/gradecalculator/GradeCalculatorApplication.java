package com.gradecalculator;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Main Application Class
 * Punto de entrada de la aplicación Spring Boot
 */
@SpringBootApplication
public class GradeCalculatorApplication {
    
    public static void main(String[] args) {
        IO.println(Runtime.version());
        SpringApplication.run(GradeCalculatorApplication.class, args);
    }
}
