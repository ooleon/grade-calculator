package com.gradecalculator.infrastructure.persistence.adapter;

import com.gradecalculator.domain.model.Grade;
import com.gradecalculator.domain.port.out.GradeRepository;
import com.gradecalculator.infrastructure.persistence.entity.GradeEntity;
import com.gradecalculator.infrastructure.persistence.mapper.GradeEntityMapper;
import com.gradecalculator.infrastructure.persistence.repository.JpaGradeRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Repository Adapter - Grade Repository Adapter
 * Implementa el puerto de salida del dominio
 * Adapta Spring Data JPA al dominio
 */
@Component
public class GradeRepositoryAdapter implements GradeRepository {
    
    private final JpaGradeRepository jpaRepository;
    private final GradeEntityMapper mapper;
    
    public GradeRepositoryAdapter(JpaGradeRepository jpaRepository, 
                                 GradeEntityMapper mapper) {
        this.jpaRepository = jpaRepository;
        this.mapper = mapper;
    }
    
    @Override
    public Grade save(Grade grade) {
        GradeEntity entity = mapper.toEntity(grade);
        GradeEntity saved = jpaRepository.save(entity);
        return mapper.toDomain(saved);
    }
    
    @Override
    public Optional<Grade> findById(String id) {
        return jpaRepository.findById(id)
                .map(mapper::toDomain);
    }
    
    @Override
    public List<Grade> findAll() {
        return jpaRepository.findAll().stream()
                .map(mapper::toDomain)
                .collect(Collectors.toList());
    }
    
    @Override
    public List<Grade> findByStudentId(String studentId) {
        return jpaRepository.findByStudentId(studentId).stream()
                .map(mapper::toDomain)
                .collect(Collectors.toList());
    }
    
    @Override
    public List<Grade> findBySubject(String subject) {
        return jpaRepository.findBySubject(subject).stream()
                .map(mapper::toDomain)
                .collect(Collectors.toList());
    }
    
    @Override
    public void deleteById(String id) {
        jpaRepository.deleteById(id);
    }
    
    @Override
    public boolean existsById(String id) {
        return jpaRepository.existsById(id);
    }
    
    @Override
    public long count() {
        return jpaRepository.count();
    }
}
