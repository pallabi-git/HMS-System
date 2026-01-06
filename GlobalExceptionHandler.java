package com.hms.user.utility;
import com.hms.user.exception.HmsException;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.ConstraintViolationException;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.LocalDateTime;
import java.util.stream.Collectors;

@RestControllerAdvice
public class GlobalExceptionHandler {
    private static final Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    @Autowired
    Environment environment;

    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    static class ApiError {
        private String errorMessage;
        private int errorCode;
        private LocalDateTime timeStamp;
    }

    @ExceptionHandler(HmsException.class)
    public ResponseEntity<ApiError> handleHmsError(HmsException ex) {
        HttpStatus http = HttpStatus.INTERNAL_SERVER_ERROR;
        ApiError body = new ApiError(environment.getProperty(ex.getMessage()), http.value(),LocalDateTime.now());
        return ResponseEntity.status(http)
                .body(body);
    }


    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiError> handleGeneric(Exception ex) {
        log.error("Unhandled exception", ex);
        HttpStatus http = HttpStatus.INTERNAL_SERVER_ERROR;
        ApiError body = new ApiError("An unexpected error occurred", http.value(),LocalDateTime.now());
        return ResponseEntity.status(http).body(body);
    }

    @ExceptionHandler({MethodArgumentNotValidException.class, ConstraintViolationException.class})
    public ResponseEntity<ApiError> handleValidationExceptions(Exception ex){
        String errormsg;
        if(ex instanceof MethodArgumentNotValidException manv){
            errormsg = manv.getBindingResult().getAllErrors().stream().map(ObjectError::getDefaultMessage).collect(Collectors.joining(","));
        } else {
            ConstraintViolationException cve = (ConstraintViolationException) ex;
            errormsg = cve.getConstraintViolations().stream().map(ConstraintViolation::getMessage).collect(Collectors.joining(","));
        }
        ApiError error = new ApiError(errormsg, HttpStatus.BAD_REQUEST.value(), LocalDateTime.now());
        return new ResponseEntity<>(error, HttpStatus.BAD_REQUEST);

    }

}
