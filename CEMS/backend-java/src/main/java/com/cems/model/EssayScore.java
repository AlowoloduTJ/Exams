package com.cems.model;

import javax.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "essay_scores", uniqueConstraints = {
    @UniqueConstraint(columnNames = {"essay_id", "examiner_id", "page_number"})
})
public class EssayScore {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "essay_id", nullable = false)
    private Essay essay;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "examiner_id", nullable = false)
    private Examiner examiner;
    
    @Column(nullable = false)
    private Integer pageNumber;
    
    @Column(nullable = false, columnDefinition = "DECIMAL(10,2)")
    private Double score;
    
    @Column(nullable = false, columnDefinition = "DECIMAL(10,2)")
    private Double cumulativeScore;
    
    @Column(columnDefinition = "TEXT")
    private String comments;
    
    private LocalDateTime scoredAt;
    
    @Column(updatable = false)
    private LocalDateTime createdAt;
    
    @PrePersist
    protected void onCreate() {
        scoredAt = LocalDateTime.now();
        createdAt = LocalDateTime.now();
    }
    
    // Getters and Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public Essay getEssay() {
        return essay;
    }
    
    public void setEssay(Essay essay) {
        this.essay = essay;
    }
    
    public Examiner getExaminer() {
        return examiner;
    }
    
    public void setExaminer(Examiner examiner) {
        this.examiner = examiner;
    }
    
    public Integer getPageNumber() {
        return pageNumber;
    }
    
    public void setPageNumber(Integer pageNumber) {
        this.pageNumber = pageNumber;
    }
    
    public Double getScore() {
        return score;
    }
    
    public void setScore(Double score) {
        this.score = score;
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
