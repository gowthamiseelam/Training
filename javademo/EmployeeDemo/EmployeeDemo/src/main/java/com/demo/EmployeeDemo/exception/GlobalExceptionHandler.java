package com.demo.EmployeeDemo.exception;


import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(EmployeeNotFound.class)
    public ResponseEntity<String> handleCourseNotFoundException(EmployeeNotFound ex) {
        System.out.println("Inside Global Exception Handler Course Not Found");
        return ResponseEntity.status(404).body(ex.getMessage());
    }



}
