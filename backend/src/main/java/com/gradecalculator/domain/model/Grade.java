package com.gradecalculator.domain.model;

import java.time.LocalDateTime;
import java.util.UUID;

/**
 * Domain Entity - Grade
 * Representa una calificación en el dominio del negocio
 * No depende de ningún framework
 */
public class Grade {
    
    private String id;
    private String studentId;
    private String studentName;
    private String subject;
    private Double score;
    private Double weight;
    private String category; // Exam, Homework, Quiz, Project, etc.
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    
    public Grade() {
        this.id = UUID.randomUUID().toString();
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }
    
    public Grade(String studentId, String studentName, String subject, 
                 Double score, Double weight, String category) {
        this();
        this.studentId = studentId;
        this.studentName = studentName;
        this.subject = subject;
        this.score = score;
        this.weight = weight;
        this.category = category;
    }
    
    // Business Logic Methods
    
    public boolean isPassingGrade() {
        return this.score >= 60.0;
    }
    
    public Double getWeightedScore() {
        if (weight == null || weight == 0) {
            return score;
        }
        return score * (weight / 100.0);
    }
    
    public void updateScore(Double newScore) {
        this.score = newScore;
        this.updatedAt = LocalDateTime.now();
    }
    
    public void updateWeight(Double newWeight) {
        this.weight = newWeight;
        this.updatedAt = LocalDateTime.now();
    }
    
    // Validation
    
    public boolean isValid() {
        return studentId != null && !studentId.isEmpty() &&
               studentName != null && !studentName.isEmpty() &&
               subject != null && !subject.isEmpty() &&
               score != null && score >= 0 && score <= 100 &&
               (weight == null || (weight >= 0 && weight <= 100));
    }
    
    // Getters and Setters
    
    public String getId() {
        return id;
    }
    
    public void setId(String id) {
        this.id = id;
    }
    
    public String getStudentId() {
        return studentId;
    }
    
    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }
    
    public String getStudentName() {
        return studentName;
    }
    
    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }
    
    public String getSubject() {
        return subject;
    }
    
    public void setSubject(String subject) {
        this.subject = subject;
    }
    
    public Double getScore() {
        return score;
    }
    
    public void setScore(Double score) {
        this.score = score;
        this.updatedAt = LocalDateTime.now();
    }
    
    public Double getWeight() {
        return weight;
    }
    
    public void setWeight(Double weight) {
        this.weight = weight;
    }
    
    public String getCategory() {
        return category;
    }
    
    public void setCategory(String category) {
        this.category = category;
    }
    
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
    
    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
    
    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }
    
    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }
    
    @Override
    public String toString() {
        return "Grade{" +
                "id='" + id + '\'' +
                ", studentId='" + studentId + '\'' +
                ", studentName='" + studentName + '\'' +
                ", subject='" + subject + '\'' +
                ", score=" + score +
                ", weight=" + weight +
                ", category='" + category + '\'' +
                '}';
    }
}
