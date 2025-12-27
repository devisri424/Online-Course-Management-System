package com.examly.springapp.controller;





import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;


import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
// import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

// import com.examly.springapp.model.Course;
import com.examly.springapp.model.Instructor;
// import com.examly.springapp.service.CourseService;
import com.examly.springapp.service.InstructorService;
@RestController
@RequestMapping("/api/instructors")
public class InstructorController {

    @Autowired
    private InstructorService instructorService;
    // private CourseService courseService;

    public InstructorController(InstructorService instructorService){
        this.instructorService=instructorService;
    }
    @PostMapping
    public ResponseEntity<Instructor> createInstructor(@RequestBody(required=false) Instructor instructor){
        if(instructor==null){
            return ResponseEntity.badRequest().build();
        }
        Instructor savedInstructor=instructorService.testAddInstructor(instructor);
        return new ResponseEntity<>(savedInstructor,HttpStatus.CREATED);
    }
    
    @GetMapping("/{id}")
    
    public ResponseEntity<Instructor>testGetInstructorById(@PathVariable Long id){
        Optional<Instructor>instructor=instructorService.testGetInstructorById(id);
        return instructor.map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
        
    }
    @PutMapping("/{id}")
    
    public ResponseEntity<Instructor>testUpdateInstructor(@PathVariable Long id,@RequestBody Instructor instructor){
        Instructor updatedInstructor=instructorService.testUpdateInstructor(id, instructor);
        return ResponseEntity.ok(updatedInstructor);
    }
    
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteInstructor(@PathVariable Long id){
        instructorService.deleteInstructor(id);
        return ResponseEntity.noContent().build();
    }
    
 
    
    @GetMapping
    public ResponseEntity<List<Instructor>>testGetAllInstructors(){
        List<Instructor>instructors=instructorService.testGetAllInstructors();
        if(instructors.isEmpty()){
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(instructors);
        
    }
    @GetMapping("/page/{page}/{size}")

    public ResponseEntity<Page<Instructor>> getAllInstructors(@PathVariable int page,@PathVariable int size){
        Pageable pageable=PageRequest.of(page,size);
        Page<Instructor> instructorPage=instructorService.testGetAllInstructors(pageable);
        return ResponseEntity.ok(instructorPage);
        
    }

    @GetMapping("/specialization/{spec}")

    public ResponseEntity<?> getBySpecialization(@PathVariable String spec){
        List<Instructor> instructors=instructorService.getInstructorBySpecialization(spec);
        if(instructors.isEmpty()){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("No instructors found with specialization: "+spec);
        }
        return  ResponseEntity.ok(instructors);
    }

    
    




}