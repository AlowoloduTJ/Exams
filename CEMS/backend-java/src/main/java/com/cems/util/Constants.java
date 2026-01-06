package com.cems.util;

public class Constants {
    public static final int MIN_QUESTIONS_THRESHOLD = 300;
    public static final double VARIANCE_THRESHOLD_PERCENTAGE = 10.0;
    public static final int FOCUS_LOSS_THRESHOLD_SECONDS = 2;
    public static final int NOISE_WARNING_THRESHOLD_SECONDS = 4;
    public static final int NOISE_LOGOUT_THRESHOLD_SECONDS = 15;
    
    public static final String ROLE_STUDENT = "STUDENT";
    public static final String ROLE_ADMIN = "ADMIN";
    public static final String ROLE_EXAMINER = "EXAMINER";
    
    public static final String EXAM_STATUS_SCHEDULED = "SCHEDULED";
    public static final String EXAM_STATUS_ONGOING = "ONGOING";
    public static final String EXAM_STATUS_COMPLETED = "COMPLETED";
    public static final String EXAM_STATUS_CANCELLED = "CANCELLED";
    
    public static final String EXAM_TYPE_OBJECTIVE = "OBJECTIVE";
    public static final String EXAM_TYPE_ESSAY = "ESSAY";
    public static final String EXAM_TYPE_MIXED = "MIXED";
    
    public static final String RESULT_STATUS_PENDING = "PENDING";
    public static final String RESULT_STATUS_GRADED = "GRADED";
    public static final String RESULT_STATUS_APPROVED = "APPROVED";
    
    public static final String ESSAY_STATUS_PENDING = "PENDING";
    public static final String ESSAY_STATUS_IN_REVIEW = "IN_REVIEW";
    public static final String ESSAY_STATUS_GRADED = "GRADED";
    public static final String ESSAY_STATUS_FLAGGED = "FLAGGED";
    
    public static final String SESSION_STATUS_IN_PROGRESS = "IN_PROGRESS";
    public static final String SESSION_STATUS_SUBMITTED = "SUBMITTED";
    public static final String SESSION_STATUS_TIMED_OUT = "TIMED_OUT";
    
    public static final String PROCTORING_EVENT_FOCUS_LOST = "FOCUS_LOST";
    public static final String PROCTORING_EVENT_NOISE_DETECTED = "NOISE_DETECTED";
    public static final String PROCTORING_EVENT_FACE_VERIFICATION_FAILED = "FACE_VERIFICATION_FAILED";
    public static final String PROCTORING_EVENT_LOGOUT = "LOGOUT";
    
    private Constants() {
        // Utility class
    }
}
