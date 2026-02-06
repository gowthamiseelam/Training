package com.demo.FinDemy.service;


import com.demo.FinDemy.beans.Course;
import com.demo.FinDemy.exceptions.CourseNotFound;
import com.demo.FinDemy.repository.CourseRepository;
import jakarta.persistence.OneToMany;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CourseServiceImpl implements CourseService {

    private final CourseRepository courseRepository;

    //constructor-based dependency injection
    public CourseServiceImpl(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    @Override
    public List<Course> getAllCourses() {
        // Implementation to fetch and return all courses
        return courseRepository.findAll(); // Placeholder return statement
    }

    @Override
    public Course getCourseById(int cid){
        Optional<Course> ob = courseRepository.findById(cid); //Avoid NullPointerException
        return ob.orElseThrow(()->new CourseNotFound("Course not found with id: " + cid));
    }
    @Override
    public void addCourse(Course course) {
        courseRepository.save(course);
    }
    @Override
    public void updateCourse(Course course) {
        Course c=courseRepository.findById(course.getCid())
                .orElseThrow(()->new CourseNotFound("Course not found with id: " + course.getCid()));

        c.setCname(course.getCname());
        c.setDuration(course.getDuration());
        courseRepository.save(c);
    }

    @Override
    public void removeById(int cid) {
        courseRepository.deleteById(cid);
    }

}
