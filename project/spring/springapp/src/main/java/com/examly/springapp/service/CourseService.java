package com.examly.springapp.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.exception.CourseNotFoundException;
import com.examly.springapp.model.Course;
import com.examly.springapp.repository.CourseRepo;

@Service
public class CourseService {
    
    private CourseRepo courseRepo;

    public CourseService(CourseRepo courseRepo){
        this.courseRepo=courseRepo;
    }
    public Course addCourse(Course course){
        return courseRepo.save(course);

    }
    public List<Course> getAllCourses(){
        return courseRepo.findAll();
    }

    // public Optional<Course> getCourseById(Long id){
    //     return courseRepo.findById(id);
    // }
    public Course getCourseById(Long id) {
    return courseRepo.findById(id)
            .orElseThrow(() -> new CourseNotFoundException(
                    "Course not found with id: " + id));
}

    public Course updateCourse(Long id, Course course){
        course.setCourseId(id);
        return courseRepo.save(course);
    }
    public List<Course> getByInstructor(Long instructorId){
        return courseRepo.findByInstructorInstructorId(instructorId);
    }

    public List<Course> getCoursesByLevel(String level){
        return courseRepo.findByLevelIgnoreCase(level);
    }


    
}
