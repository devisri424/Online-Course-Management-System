package com.examly.springapp.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.Course;
import com.examly.springapp.service.CourseService;
@RestController
@RequestMapping("/api/courses")
public class CourseController {


  private CourseService courseService;

  public CourseController(CourseService courseService){
    this.courseService=courseService;
  }

    @PostMapping

    public ResponseEntity<Course> addCourse(@RequestBody Course course){
      Course savedCourse=courseService.addCourse(course);
      return new ResponseEntity<>(savedCourse,HttpStatus.CREATED);
    }
  

    @GetMapping
    public ResponseEntity<List<Course>> getAllCourses(){
      List<Course> courses=courseService.getAllCourses();
      if(courses.isEmpty()){
        return ResponseEntity.noContent().build();
      }
      return ResponseEntity.ok(courses);
    }

    // @GetMapping("/{id}")

    // public ResponseEntity<Course> getCourseById(@PathVariable Long id){
    //   Optional<Course> course=courseService.getCourseById(id);
    //   return course.map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    // }
    @GetMapping("/{id}")
    public ResponseEntity<Course> getCourseById(@PathVariable Long id){
    Course course = courseService.getCourseById(id);
    return ResponseEntity.ok(course);
}


    @PutMapping("/{id}")

    public ResponseEntity<Course> updateCourse(@PathVariable Long id,@RequestBody Course course){
      return ResponseEntity.ok(courseService.updateCourse(id, course));
    }
    @GetMapping("/instructor/{id}")
    public ResponseEntity<List<Course>> getCoursesByInstructor(@PathVariable Long id){
        List<Course> courses=courseService.getByInstructor(id);
        if(courses.isEmpty()){
            return ResponseEntity.noContent().build();

        }
        return ResponseEntity.ok(courses);
    }

    @GetMapping("/level/{level}")

    public ResponseEntity<?> getCourseByLevel(@PathVariable String level){
      List<Course> courses=courseService.getCoursesByLevel(level);
      if(courses.isEmpty()){
        return ResponseEntity.status(HttpStatus.NO_CONTENT).body("No courses found at level: "+level);
      }
      return ResponseEntity.ok(courses);
    }
    
}
