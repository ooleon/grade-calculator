package com.gradecalculator.infrastructure.web.controller;

import com.gradecalculator.domain.model.Grade;
import com.gradecalculator.domain.port.in.GradeUseCase;
import com.gradecalculator.infrastructure.web.dto.AverageResponse;
import com.gradecalculator.infrastructure.web.dto.GradeRequest;
import com.gradecalculator.infrastructure.web.dto.GradeResponse;
import com.gradecalculator.infrastructure.web.mapper.GradeDtoMapper;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

/**
 * REST Controller - Grade Controller
 * Adaptador de entrada HTTP
 * Expone los endpoints de la API
 */
@RestController
@RequestMapping("/api/grades")
@CrossOrigin(origins = "${cors.allowed-origins}")
public class GradeController {
    
    private final GradeUseCase gradeUseCase;
    private final GradeDtoMapper mapper;
    
    public GradeController(GradeUseCase gradeUseCase, GradeDtoMapper mapper) {
        this.gradeUseCase = gradeUseCase;
        this.mapper = mapper;
    }
    
    @PostMapping
    public ResponseEntity<GradeResponse> createGrade(@Valid @RequestBody GradeRequest request) {
        Grade grade = mapper.toDomain(request);
        Grade created = gradeUseCase.createGrade(grade);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(mapper.toResponse(created));
    }
    
    @GetMapping
    public ResponseEntity<List<GradeResponse>> getAllGrades() {
        List<GradeResponse> grades = gradeUseCase.getAllGrades().stream()
                .map(mapper::toResponse)
                .collect(Collectors.toList());
        return ResponseEntity.ok(grades);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<GradeResponse> getGradeById(@PathVariable String id) {
        Grade grade = gradeUseCase.getGradeById(id);
        return ResponseEntity.ok(mapper.toResponse(grade));
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<GradeResponse> updateGrade(
            @PathVariable String id,
            @Valid @RequestBody GradeRequest request) {
        Grade grade = mapper.toDomain(request);
        Grade updated = gradeUseCase.updateGrade(id, grade);
        return ResponseEntity.ok(mapper.toResponse(updated));
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteGrade(@PathVariable String id) {
        gradeUseCase.deleteGrade(id);
        return ResponseEntity.noContent().build();
    }
    
    @GetMapping("/student/{studentId}")
    public ResponseEntity<List<GradeResponse>> getGradesByStudent(
            @PathVariable String studentId) {
        List<GradeResponse> grades = gradeUseCase.getGradesByStudentId(studentId).stream()
                .map(mapper::toResponse)
                .collect(Collectors.toList());
        return ResponseEntity.ok(grades);
    }
    
    @GetMapping("/subject/{subject}")
    public ResponseEntity<List<GradeResponse>> getGradesBySubject(
            @PathVariable String subject) {
        List<GradeResponse> grades = gradeUseCase.getGradesBySubject(subject).stream()
                .map(mapper::toResponse)
                .collect(Collectors.toList());
        return ResponseEntity.ok(grades);
    }
    
    @GetMapping("/calculate/{studentId}")
    public ResponseEntity<AverageResponse> calculateAverage(
            @PathVariable String studentId) {
        Double simpleAverage = gradeUseCase.calculateStudentAverage(studentId);
        Double weightedAverage = gradeUseCase.calculateWeightedAverage(studentId);
        List<Grade> grades = gradeUseCase.getGradesByStudentId(studentId);
        
        AverageResponse response = AverageResponse.builder()
                .studentId(studentId)
                .simpleAverage(simpleAverage)
                .weightedAverage(weightedAverage)
                .totalGrades(grades.size())
                .letterGrade(AverageResponse.calculateLetterGrade(weightedAverage))
                .isPassing(weightedAverage >= 60.0)
                .build();
        
        return ResponseEntity.ok(response);
    }
}
