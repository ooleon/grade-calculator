package com.gradecalculator.domain.port.out;

import com.gradecalculator.domain.model.Grade;
import java.util.List;
import java.util.Optional;

/**
 * Output Port - Repository Interface
 * Define el contrato para persistencia sin implementación
 * Hexagonal Architecture - Puerto de Salida
 */
public interface GradeRepository {
    
    Grade save(Grade grade);
    
    Optional<Grade> findById(String id);
    
    List<Grade> findAll();
    
    List<Grade> findByStudentId(String studentId);
    
    List<Grade> findBySubject(String subject);
    
    void deleteById(String id);
    
    boolean existsById(String id);
    
    long count();
}
