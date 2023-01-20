package com.gradecalculator.infrastructure.persistence.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

/**
 * JPA Entity - Grade Entity
 * Adaptador de infraestructura para persistencia
 * Mapea el modelo de dominio a la base de datos
 */
@Entity
@Table(name = "grades")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class GradeEntity {
    
    @Id
    private String id;
    
    @Column(nullable = false)
    private String studentId;
    
    @Column(nullable = false)
    private String studentName;
    
    @Column(nullable = false)
    private String subject;
    
    @Column(nullable = false)
    private Double score;
    
    @Column
    private Double weight;
    
    @Column
    private String category;
    
    @Column(nullable = false)
    private LocalDateTime createdAt;
    
    @Column(nullable = false)
    private LocalDateTime updatedAt;
    
    @PrePersist
    protected void onCreate() {
        if (createdAt == null) {
            createdAt = LocalDateTime.now();
        }
        if (updatedAt == null) {
            updatedAt = LocalDateTime.now();
        }
    }
    
    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }
}
