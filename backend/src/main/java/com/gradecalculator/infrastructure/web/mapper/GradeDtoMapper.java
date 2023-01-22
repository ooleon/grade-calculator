package com.gradecalculator.infrastructure.web.mapper;

import com.gradecalculator.domain.model.Grade;
import com.gradecalculator.infrastructure.web.dto.GradeRequest;
import com.gradecalculator.infrastructure.web.dto.GradeResponse;
import org.springframework.stereotype.Component;

/**
 * Mapper - Grade DTO Mapper
 * Convierte entre DTOs y modelo de dominio
 */
@Component
public class GradeDtoMapper {
    
    public Grade toDomain(GradeRequest request) {
        if (request == null) {
            return null;
        }
        
        return new Grade(
                request.getStudentId(),
                request.getStudentName(),
                request.getSubject(),
                request.getScore(),
                request.getWeight(),
                request.getCategory()
        );
    }
    
    public GradeResponse toResponse(Grade grade) {
        if (grade == null) {
            return null;
        }
        
        return GradeResponse.builder()
                .id(grade.getId())
                .studentId(grade.getStudentId())
                .studentName(grade.getStudentName())
                .subject(grade.getSubject())
                .score(grade.getScore())
                .weight(grade.getWeight())
                .category(grade.getCategory())
                .createdAt(grade.getCreatedAt())
                .updatedAt(grade.getUpdatedAt())
                .isPassing(grade.isPassingGrade())
                .weightedScore(grade.getWeightedScore())
                .build();
    }
}
