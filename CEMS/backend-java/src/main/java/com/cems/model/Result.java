package com.cems.model;

import javax.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "results", uniqueConstraints = {
    @UniqueConstraint(columnNames = {"student_id", "exam_id"})
})
public class Result {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "student_id", nullable = false)
    private Student student;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "exam_id", nullable = false)
    private Exam exam;
    
    @Column(nullable = false)
    private Integer objectiveScore = 0;
    
    @Column(nullable = false)
    private Integer totalObjectivePoints = 0;
    
    @Column(nullable = false, columnDefinition = "DECIMAL(10,2) DEFAULT 0.00")
    private Double essayScore = 0.0;
    
    @Column(nullable = false)
    private Integer totalEssayPoints = 0;
    
    @Column(nullable = false, columnDefinition = "DECIMAL(10,2) DEFAULT 0.00")
    private Double totalScore = 0.0;
    
    @Column(nullable = false)
    private Integer totalPoints = 0;
    
    @Column(nullable = false, columnDefinition = "DECIMAL(5,2) DEFAULT 0.00")
    private Double percentage = 0.0;
    
    @Column(length = 10)
    private String grade;
    
    @Column(length = 50)
    private String status = "PENDING"; // PENDING, GRADED, APPROVED
    
    private LocalDateTime submittedAt;
    
    private LocalDateTime gradedAt;
    
    @Column(nullable = false)
    private Boolean varianceFlagged = false;
    
    @Column(updatable = false)
    private LocalDateTime createdAt;
    
    private LocalDateTime updatedAt;
    
    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }
    
    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }
    
    // Getters and Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public Student getStudent() {
        return student;
    }
    
    public void setStudent(Student student) {
        this.student = student;
    }
    
    public Exam getExam() {
        return exam;
    }
    
    public void setExam(Exam exam) {
        this.exam = exam;
    }
    
    public Integer getObjectiveScore() {
        return objectiveScore;
    }
    
    public void setObjectiveScore(Integer objectiveScore) {
        this.objectiveScore = objectiveScore;
    }
    
    public Integer getTotalObjectivePoints() {
        return totalObjectivePoints;
    }
    
    public void setTotalObjectivePoints(Integer totalObjectivePoints) {
        this.totalObjectivePoints = totalObjectivePoints;
    }
    
    public Double getEssayScore() {
        return essayScore;
    }
    
    public void setEssayScore(Double essayScore) {
        this.essayScore = essayScore;
    }
    
    public Integer getTotalEssayPoints() {
        return totalEssayPoints;
    }
    
    public void setTotalEssayPoints(Integer totalEssayPoints) {
        this.totalEssayPoints = totalEssayPoints;
    }
    
    public Double getTotalScore() {
        return totalScore;
    }
    
    public void setTotalScore(Double totalScore) {
        this.totalScore = totalScore;
    }
    
    public Integer getTotalPoints() {
        return totalPoints;
    }
    
    public void setTotalPoints(Integer totalPoints) {
        this.totalPoints = totalPoints;
    }
    
    public Double getPercentage() {
        return percentage;
    }
    
    public void setPercentage(Double percentage) {
        this.percentage = percentage;
    }
    
    public String getGrade() {
        return grade;
    }
    
    public void setGrade(String grade) {
        this.grade = grade;
    }
    
    public String getStatus() {
        return status;
    }
    
    public void setStatus(String status) {
        this.status = status;
    }
    
    public LocalDateTime getSubmittedAt() {
        return submittedAt;
    }
    
    public void setSubmittedAt(LocalDateTime submittedAt) {
        this.submittedAt = submittedAt;
    }
    
    public LocalDateTime getGradedAt() {
        return gradedAt;
    }
    
    public void setGradedAt(LocalDateTime gradedAt) {
        this.gradedAt = gradedAt;
    }
    
    public Boolean getVarianceFlagged() {
        return varianceFlagged;
    }
    
    public void setVarianceFlagged(Boolean varianceFlagged) {
        this.varianceFlagged = varianceFlagged;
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
}
