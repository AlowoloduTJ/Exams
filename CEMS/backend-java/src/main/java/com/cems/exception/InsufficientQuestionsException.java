package com.cems.exception;

public class InsufficientQuestionsException extends RuntimeException {
    public InsufficientQuestionsException(String message) {
        super(message);
    }
    
    public InsufficientQuestionsException(int required, int available) {
        super(String.format("Insufficient questions. Required: %d, Available: %d", required, available));
    }
}
