package com.gradecalculator.infrastructure.web.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.*;
import lombok.*;

import java.time.LocalDateTime;

/**
 * DTO - Grade Request
 * Data Transfer Object para requests de creación/actualización
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class GradeRequest {
    
    @NotBlank(message = "Student ID is required")
    private String studentId;
    
    @NotBlank(message = "Student name is required")
    private String studentName;
    
    @NotBlank(message = "Subject is required")
    private String subject;
    
    @NotNull(message = "Score is required")
    @Min(value = 0, message = "Score must be at least 0")
    @Max(value = 100, message = "Score must be at most 100")
    private Double score;
    
    @Min(value = 0, message = "Weight must be at least 0")
    @Max(value = 100, message = "Weight must be at most 100")
    private Double weight;
    
    private String category;
}
