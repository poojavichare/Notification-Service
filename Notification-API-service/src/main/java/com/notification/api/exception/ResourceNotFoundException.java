package com.notification.api.exception;

import com.notification.api.exception.handler.GlobalExceptionHandler;
import lombok.Getter;

public class ResourceNotFoundException extends GlobalExceptionHandler implements AbstractException{
    Integer statusCode;

    @Override
    public int getStatusCode() {
        return statusCode;
    }

    @Override
    public String getErrorMessage() {
        return getMessage();
    }

    public ResourceNotFoundException(String message) {
        super(message);
    }

    public ResourceNotFoundException(String message,Integer statusCode) {
        super(message);
        this.statusCode = statusCode;
    }
}
