package com.gradecalculator.domain.port.in;

import com.gradecalculator.domain.model.Grade;
import java.util.List;

/**
 * Input Port - Use Case Interface
 * Define las operaciones que la aplicación puede realizar
 * Hexagonal Architecture - Puerto de Entrada
 */
public interface GradeUseCase {
    
    Grade createGrade(Grade grade);
    
    Grade updateGrade(String id, Grade grade);
    
    void deleteGrade(String id);
    
    Grade getGradeById(String id);
    
    List<Grade> getAllGrades();
    
    List<Grade> getGradesByStudentId(String studentId);
    
    List<Grade> getGradesBySubject(String subject);
    
    Double calculateStudentAverage(String studentId);
    
    Double calculateWeightedAverage(String studentId);
}
