package com.gradecalculator.infrastructure.persistence.repository;

import com.gradecalculator.infrastructure.persistence.entity.GradeEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Spring Data JPA Repository
 * Interfaz para operaciones de base de datos
 */
@Repository
public interface JpaGradeRepository extends JpaRepository<GradeEntity, String> {
    
    List<GradeEntity> findByStudentId(String studentId);
    
    List<GradeEntity> findBySubject(String subject);
    
    List<GradeEntity> findByStudentIdAndSubject(String studentId, String subject);
}
