package com.cems.exception;

public class SingleDeviceViolationException extends RuntimeException {
    public SingleDeviceViolationException(String message) {
        super(message);
    }
}
