package com.gradecalculator.infrastructure.web.dto;

import lombok.*;

/**
 * DTO - Average Calculation Response
 * Response para cálculos de promedio
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AverageResponse {
    
    private String studentId;
    private Double simpleAverage;
    private Double weightedAverage;
    private Integer totalGrades;
    private String letterGrade;
    private Boolean isPassing;
    
    public static String calculateLetterGrade(Double average) {
        if (average >= 90) return "A";
        if (average >= 80) return "B";
        if (average >= 70) return "C";
        if (average >= 60) return "D";
        return "F";
    }
}
