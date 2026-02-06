package com.demo.FinDemy.exceptions;

public class CourseNotFound extends RuntimeException{
    public CourseNotFound(String message) {
        super(message);
    }
}
