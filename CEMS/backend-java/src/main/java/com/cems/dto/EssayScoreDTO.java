package com.cems.dto;

import java.time.LocalDateTime;

public class EssayScoreDTO {
    private Long id;
    private Long essayId;
    private Long examinerId;
    private String examinerName;
    private String examinerEmail;
    private Double score;
    private Integer pageNumber;
    private Double cumulativeScore;
    private String comments;
    private LocalDateTime scoredAt;
    private LocalDateTime createdAt;
    
    public EssayScoreDTO() {
    }
    
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public Long getEssayId() {
        return essayId;
    }
    
    public void setEssayId(Long essayId) {
        this.essayId = essayId;
    }
    
    public Long getExaminerId() {
        return examinerId;
    }
    
    public void setExaminerId(Long examinerId) {
        this.examinerId = examinerId;
    }
    
    public String getExaminerName() {
        return examinerName;
    }
    
    public void setExaminerName(String examinerName) {
        this.examinerName = examinerName;
    }
    
    public String getExaminerEmail() {
        return examinerEmail;
    }
    
    public void setExaminerEmail(String examinerEmail) {
        this.examinerEmail = examinerEmail;
    }
    
    public Double getScore() {
        return score;
    }
    
    public void setScore(Double score) {
        this.score = score;
    }
    
    public Integer getPageNumber() {
        return pageNumber;
    }
    
    public void setPageNumber(Integer pageNumber) {
        this.pageNumber = pageNumber;
    }
    
    public Double getCumulativeScore() {
        return cumulativeScore;
    }
    
    public void setCumulativeScore(Double cumulativeScore) {
        this.cumulativeScore = cumulativeScore;
    }
    
    public String getComments() {
        return comments;
    }
    
    public void setComments(String comments) {
        this.comments = comments;
    }
    
    public LocalDateTime getScoredAt() {
        return scoredAt;
    }
    
    public void setScoredAt(LocalDateTime scoredAt) {
        this.scoredAt = scoredAt;
    }
    
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
    
    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}
