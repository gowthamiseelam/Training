package com.demo.FinDemy.exceptions;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(CourseNotFound.class)
    public ResponseEntity<String> handleCourseNotFoundException(CourseNotFound ex) {
        System.out.println("Inside Global Exception Handler Course Not Found");
        return ResponseEntity.status(404).body(ex.getMessage());
    }

    @ExceptionHandler(TrainerNotFound.class)
    public ResponseEntity<String> handleTrainerNotFoundException(TrainerNotFound ex) {
        System.out.println("Inside Global Exception Handler Trainer Not Found");
        return ResponseEntity.status(404).body(ex.getMessage());
    }



}
