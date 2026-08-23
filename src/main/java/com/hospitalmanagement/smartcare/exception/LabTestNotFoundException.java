package com.hospitalmanagement.smartcare.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.NOT_FOUND)
public class LabTestNotFoundException extends RuntimeException {

    public LabTestNotFoundException(String message) {
        super(message);
    }

    public LabTestNotFoundException(String message, Throwable cause) {
        super(message, cause);
    }
}