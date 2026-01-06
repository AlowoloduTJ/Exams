package com.cems.dto;

import java.time.LocalDateTime;
import java.util.List;

public class ResultDTO {
    private Long id;
    private Long studentId;
    private String studentMatricNumber;
    private String studentName;
    private Long examId;
    private String examName;
    private String examType;
    private Integer objectiveScore;
    private Integer totalObjectivePoints;
    private Double essayScore;
    private Integer totalEssayPoints;
    private Double totalScore;
    private Integer totalPoints;
    private Double percentage;
    private String grade;
    private String status; // PENDING, GRADED, APPROVED
    private LocalDateTime submittedAt;
    private LocalDateTime gradedAt;
    private List<EssayScoreDTO> essayScores;
    private boolean varianceFlagged;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    
    public ResultDTO() {
    }
    
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public Long getStudentId() {
        return studentId;
    }
    
    public void setStudentId(Long studentId) {
        this.studentId = studentId;
    }
    
    public String getStudentMatricNumber() {
        return studentMatricNumber;
    }
    
    public void setStudentMatricNumber(String studentMatricNumber) {
        this.studentMatricNumber = studentMatricNumber;
    }
    
    public String getStudentName() {
        return studentName;
    }
    
    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }
    
    public Long getExamId() {
        return examId;
    }
    
    public void setExamId(Long examId) {
        this.examId = examId;
    }
    
    public String getExamName() {
        return examName;
    }
    
    public void setExamName(String examName) {
        this.examName = examName;
    }
    
    public String getExamType() {
        return examType;
    }
    
    public void setExamType(String examType) {
        this.examType = examType;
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
    
    public List<EssayScoreDTO> getEssayScores() {
        return essayScores;
    }
    
    public void setEssayScores(List<EssayScoreDTO> essayScores) {
        this.essayScores = essayScores;
    }
    
    public boolean isVarianceFlagged() {
        return varianceFlagged;
    }
    
    public void setVarianceFlagged(boolean varianceFlagged) {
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
