package com.API_PROJ.EcommerceSpringAPI.Exception;

import org.springframework.core.annotation.MergedAnnotationPredicates;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

@ControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<Map<String, Object>> handleresponse(ResourceNotFoundException ex){
        Map<String,Object>errorresponse=new HashMap<>();
        errorresponse.put("timestamp", LocalDateTime.now());
        errorresponse.put("status", HttpStatus.NOT_FOUND.value());
        errorresponse.put("error","data is not found");
        errorresponse.put("message",ex.getMessage());

        return new ResponseEntity<>(errorresponse, HttpStatus.NOT_FOUND);
    }

    public ResponseEntity<Map<String,Object>>handleGeneralError(Exception ex){
        Map<String,Object>error=new HashMap<>();
        error.put("timestamp",LocalDateTime.now());
        error.put("status",HttpStatus.INTERNAL_SERVER_ERROR.value());
        error.put("error","internal Server error");
        error.put("message",ex.getMessage());
        return new ResponseEntity<>(error, HttpStatus.INTERNAL_SERVER_ERROR);
    }












}
