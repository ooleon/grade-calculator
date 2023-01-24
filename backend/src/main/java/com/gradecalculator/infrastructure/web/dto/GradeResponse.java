package com.gradecalculator.infrastructure.web.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.*;

import java.time.LocalDateTime;

/**
 * DTO - Grade Response
 * Data Transfer Object para responses
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class GradeResponse {
    
    private String id;
    private String studentId;
    private String studentName;
    private String subject;
    private Double score;
    private Double weight;
    private String category;
    
    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private LocalDateTime createdAt;
    
    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private LocalDateTime updatedAt;
    
    private Boolean isPassing;
    private Double weightedScore;
}
