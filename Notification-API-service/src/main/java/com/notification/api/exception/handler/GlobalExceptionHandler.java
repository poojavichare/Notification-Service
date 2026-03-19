package com.notification.api.exception.handler;

import com.notification.api.exception.AbstractException;
import com.notification.api.exception.ResourceNotFoundException;
import com.notification.api.exception.ValidationException;
import com.notification.api.utils.CommonUtils;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.function.Supplier;

@RestControllerAdvice
public class GlobalExceptionHandler {
    public GlobalExceptionHandler(String meesage) {
    }

    public GlobalExceptionHandler(String message,Integer statusCode) {

    }

    @ExceptionHandler(ValidationException.class)
    public ResponseEntity<String> handleValidationException(ValidationException exception){
        if(CommonUtils.isNotEmpty(exception.getStatusCode())){
            return ResponseEntity.status(exception.getStatusCode()).body(exception.getMessage());
        }
        return ResponseEntity.badRequest().body(exception.getMessage());
    }

    public ResponseEntity<String> handleResourceNotFoundException(ResourceNotFoundException exception){
        return ResponseEntity.badRequest().body(exception.getMessage());
    }


    public void genericExceptionHandler(final AbstractException exception,final Supplier<ResponseEntity<String>> runner){
        if(CommonUtils.isNotEmpty(exception.getStatusCode())){
            return ResponseEntity.status(exception.getStatusCode()).body(exception.getErrorMessage());
        }

        return ResponseEntity.badRequest().body(exception.getErrorMessage());
    }

}
