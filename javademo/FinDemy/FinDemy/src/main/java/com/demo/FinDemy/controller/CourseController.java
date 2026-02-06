package com.demo.FinDemy.controller;

import com.demo.FinDemy.beans.Course;
import com.demo.FinDemy.service.CourseService;
//import org.springframework.beans.factory.annotation.Autowired;
import lombok.Data;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/course") //Common url used at class level as inside class we need to specify which api we use->get,post
public class CourseController {

    //create obj and wiring create config issues during testing so use paramconstructor automatically
    private final CourseService courseService;

    //constructor-based dependency injection best for testing
    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    @GetMapping("/courses")
    public ResponseEntity<List<Course>> getAllCourses() {
        List<Course> courses= courseService.getAllCourses();
        return ResponseEntity.ok(courses);
        // This method would typically interact with a service layer to fetch data

    }
    @GetMapping("/courses/{cid}")
    public ResponseEntity<Course> getCourseById(@PathVariable int cid){
        Course course= courseService.getCourseById(cid);
        return ResponseEntity.ok(course);
    }

    @PostMapping("/courses")
    public ResponseEntity<String> createCourse(@RequestBody Course course) {
        courseService.addCourse(course);
        return ResponseEntity.status(201).body("Course created successfully");

    }

    @PutMapping("/courses/{cid}")
    public ResponseEntity<String> updateCourse(@PathVariable int cid, @RequestBody Course course){
        courseService.updateCourse(course);
        return ResponseEntity.status(201).body("Course updated successfully");
    }

    @DeleteMapping("/courses/{cid}")
    public ResponseEntity<String> deleteCourse(@PathVariable int cid) {
        courseService.removeById(cid);
        return ResponseEntity.status(200).body("Course deleted successfully "+cid);
    }



}
