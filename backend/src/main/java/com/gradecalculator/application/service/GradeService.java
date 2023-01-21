package com.gradecalculator.application.service;

import com.gradecalculator.domain.exception.GradeNotFoundException;
import com.gradecalculator.domain.exception.InvalidGradeException;
import com.gradecalculator.domain.model.Grade;
import com.gradecalculator.domain.port.in.GradeUseCase;
import com.gradecalculator.domain.port.out.GradeRepository;

import java.util.List;

/**
 * Application Service - Grade Service
 * Implementa los casos de uso definidos en el puerto de entrada
 * Coordina la lógica de aplicación
 */
public class GradeService implements GradeUseCase {
    
    private final GradeRepository gradeRepository;
    
    public GradeService(GradeRepository gradeRepository) {
        this.gradeRepository = gradeRepository;
    }
    
    @Override
    public Grade createGrade(Grade grade) {
        validateGrade(grade);
        return gradeRepository.save(grade);
    }
    
    @Override
    public Grade updateGrade(String id, Grade grade) {
        if (!gradeRepository.existsById(id)) {
            throw new GradeNotFoundException(id);
        }
        
        validateGrade(grade);
        grade.setId(id);
        return gradeRepository.save(grade);
    }
    
    @Override
    public void deleteGrade(String id) {
        if (!gradeRepository.existsById(id)) {
            throw new GradeNotFoundException(id);
        }
        gradeRepository.deleteById(id);
    }
    
    @Override
    public Grade getGradeById(String id) {
        return gradeRepository.findById(id)
                .orElseThrow(() -> new GradeNotFoundException(id));
    }
    
    @Override
    public List<Grade> getAllGrades() {
        return gradeRepository.findAll();
    }
    
    @Override
    public List<Grade> getGradesByStudentId(String studentId) {
        return gradeRepository.findByStudentId(studentId);
    }
    
    @Override
    public List<Grade> getGradesBySubject(String subject) {
        return gradeRepository.findBySubject(subject);
    }
    
    @Override
    public Double calculateStudentAverage(String studentId) {
        List<Grade> grades = gradeRepository.findByStudentId(studentId);
        
        if (grades.isEmpty()) {
            return 0.0;
        }
        
        double sum = grades.stream()
                .mapToDouble(Grade::getScore)
                .sum();
        
        return sum / grades.size();
    }
    
    @Override
    public Double calculateWeightedAverage(String studentId) {
        List<Grade> grades = gradeRepository.findByStudentId(studentId);
        
        if (grades.isEmpty()) {
            return 0.0;
        }
        
        // Check if all grades have weights
        boolean allHaveWeights = grades.stream()
                .allMatch(g -> g.getWeight() != null && g.getWeight() > 0);
        
        if (!allHaveWeights) {
            // If not all have weights, return simple average
            return calculateStudentAverage(studentId);
        }
        
        double totalWeightedScore = grades.stream()
                .mapToDouble(Grade::getWeightedScore)
                .sum();
        
        double totalWeight = grades.stream()
                .mapToDouble(Grade::getWeight)
                .sum();
        
        if (totalWeight == 0) {
            return 0.0;
        }
        
        return (totalWeightedScore / totalWeight) * 100;
    }
    
    private void validateGrade(Grade grade) {
        if (!grade.isValid()) {
            throw new InvalidGradeException("Grade validation failed: " + grade);
        }
    }
}
