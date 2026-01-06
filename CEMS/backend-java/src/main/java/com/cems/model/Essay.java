package com.cems.model;

import javax.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "essays")
public class Essay {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "student_id", nullable = false)
    private Student student;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "exam_id", nullable = false)
    private Exam exam;
    
    @Column(nullable = false, columnDefinition = "TEXT")
    private String filePath;
    
    @Column(nullable = false)
    private String fileName;
    
    private Long fileSize;
    
    @Column(length = 100)
    private String mimeType;
    
    @Column(nullable = false)
    private Integer pageCount = 1;
    
    @Column(nullable = false)
    private Integer wordCount = 0;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "examiner_1_id")
    private Examiner examiner1;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "examiner_2_id")
    private Examiner examiner2;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "examiner_3_id")
    private Examiner examiner3;
    
    @Column(nullable = false)
    private Boolean varianceFlagged = false;
    
    @Column(columnDefinition = "DECIMAL(5,2)")
    private Double variancePercentage;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "fourth_examiner_id")
    private Examiner fourthExaminer;
    
    @Column(length = 50)
    private String status = "PENDING"; // PENDING, IN_REVIEW, GRADED, FLAGGED
    
    private LocalDateTime uploadedAt;
    
    @Column(updatable = false)
    private LocalDateTime createdAt;
    
    private LocalDateTime updatedAt;
    
    @PrePersist
    protected void onCreate() {
        uploadedAt = LocalDateTime.now();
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
    
    public String getFilePath() {
        return filePath;
    }
    
    public void setFilePath(String filePath) {
        this.filePath = filePath;
    }
    
    public String getFileName() {
        return fileName;
    }
    
    public void setFileName(String fileName) {
        this.fileName = fileName;
    }
    
    public Long getFileSize() {
        return fileSize;
    }
    
    public void setFileSize(Long fileSize) {
        this.fileSize = fileSize;
    }
    
    public String getMimeType() {
        return mimeType;
    }
    
    public void setMimeType(String mimeType) {
        this.mimeType = mimeType;
    }
    
    public Integer getPageCount() {
        return pageCount;
    }
    
    public void setPageCount(Integer pageCount) {
        this.pageCount = pageCount;
    }
    
    public Integer getWordCount() {
        return wordCount;
    }
    
    public void setWordCount(Integer wordCount) {
        this.wordCount = wordCount;
    }
    
    public Examiner getExaminer1() {
        return examiner1;
    }
    
    public void setExaminer1(Examiner examiner1) {
        this.examiner1 = examiner1;
    }
    
    public Examiner getExaminer2() {
        return examiner2;
    }
    
    public void setExaminer2(Examiner examiner2) {
        this.examiner2 = examiner2;
    }
    
    public Examiner getExaminer3() {
        return examiner3;
    }
    
    public void setExaminer3(Examiner examiner3) {
        this.examiner3 = examiner3;
    }
    
    public Boolean getVarianceFlagged() {
        return varianceFlagged;
    }
    
    public void setVarianceFlagged(Boolean varianceFlagged) {
        this.varianceFlagged = varianceFlagged;
    }
    
    public Double getVariancePercentage() {
        return variancePercentage;
    }
    
    public void setVariancePercentage(Double variancePercentage) {
        this.variancePercentage = variancePercentage;
    }
    
    public Examiner getFourthExaminer() {
        return fourthExaminer;
    }
    
    public void setFourthExaminer(Examiner fourthExaminer) {
        this.fourthExaminer = fourthExaminer;
    }
    
    public String getStatus() {
        return status;
    }
    
    public void setStatus(String status) {
        this.status = status;
    }
    
    public LocalDateTime getUploadedAt() {
        return uploadedAt;
    }
    
    public void setUploadedAt(LocalDateTime uploadedAt) {
        this.uploadedAt = uploadedAt;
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
