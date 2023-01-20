package com.gradecalculator.infrastructure.persistence.mapper;

import com.gradecalculator.domain.model.Grade;
import com.gradecalculator.infrastructure.persistence.entity.GradeEntity;
import org.springframework.stereotype.Component;

/**
 * Mapper - Grade Entity Mapper
 * Convierte entre el modelo de dominio y la entidad JPA
 */
@Component
public class GradeEntityMapper {
    
    public GradeEntity toEntity(Grade grade) {
        if (grade == null) {
            return null;
        }
        
        return GradeEntity.builder()
                .id(grade.getId())
                .studentId(grade.getStudentId())
                .studentName(grade.getStudentName())
                .subject(grade.getSubject())
                .score(grade.getScore())
                .weight(grade.getWeight())
                .category(grade.getCategory())
                .createdAt(grade.getCreatedAt())
                .updatedAt(grade.getUpdatedAt())
                .build();
    }
    
    public Grade toDomain(GradeEntity entity) {
        if (entity == null) {
            return null;
        }
        
        Grade grade = new Grade();
        grade.setId(entity.getId());
        grade.setStudentId(entity.getStudentId());
        grade.setStudentName(entity.getStudentName());
        grade.setSubject(entity.getSubject());
        grade.setScore(entity.getScore());
        grade.setWeight(entity.getWeight());
        grade.setCategory(entity.getCategory());
        grade.setCreatedAt(entity.getCreatedAt());
        grade.setUpdatedAt(entity.getUpdatedAt());
        
        return grade;
    }
}
