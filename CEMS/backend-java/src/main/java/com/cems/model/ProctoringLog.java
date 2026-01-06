package com.cems.model;

import javax.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "proctoring_logs")
public class ProctoringLog {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "student_id", nullable = false)
    private Student student;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "exam_id")
    private Exam exam;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "session_id")
    private ExamSession session;
    
    @Column(nullable = false, length = 50)
    private String eventType; // FOCUS_LOST, NOISE_DETECTED, FACE_VERIFICATION_FAILED, LOGOUT
    
    @Column(columnDefinition = "TEXT")
    private String eventDescription;
    
    @Column(length = 20)
    private String severity = "WARNING"; // INFO, WARNING, CRITICAL
    
    private Boolean cameraActive;
    
    private Boolean microphoneActive;
    
    private Boolean speakerActive;
    
    @Column(length = 45)
    private String ipAddress;
    
    @Column(columnDefinition = "TEXT")
    private String userAgent;
    
    @Column(updatable = false)
    private LocalDateTime createdAt;
    
    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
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
    
    public ExamSession getSession() {
        return session;
    }
    
    public void setSession(ExamSession session) {
        this.session = session;
    }
    
    public String getEventType() {
        return eventType;
    }
    
    public void setEventType(String eventType) {
        this.eventType = eventType;
    }
    
    public String getEventDescription() {
        return eventDescription;
    }
    
    public void setEventDescription(String eventDescription) {
        this.eventDescription = eventDescription;
    }
    
    public String getSeverity() {
        return severity;
    }
    
    public void setSeverity(String severity) {
        this.severity = severity;
    }
    
    public Boolean getCameraActive() {
        return cameraActive;
    }
    
    public void setCameraActive(Boolean cameraActive) {
        this.cameraActive = cameraActive;
    }
    
    public Boolean getMicrophoneActive() {
        return microphoneActive;
    }
    
    public void setMicrophoneActive(Boolean microphoneActive) {
        this.microphoneActive = microphoneActive;
    }
    
    public Boolean getSpeakerActive() {
        return speakerActive;
    }
    
    public void setSpeakerActive(Boolean speakerActive) {
        this.speakerActive = speakerActive;
    }
    
    public String getIpAddress() {
        return ipAddress;
    }
    
    public void setIpAddress(String ipAddress) {
        this.ipAddress = ipAddress;
    }
    
    public String getUserAgent() {
        return userAgent;
    }
    
    public void setUserAgent(String userAgent) {
        this.userAgent = userAgent;
    }
    
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
    
    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}
