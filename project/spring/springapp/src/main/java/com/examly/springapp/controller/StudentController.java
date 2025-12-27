package com.examly.springapp.controller;

import java.util.List;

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

import com.examly.springapp.model.Student;
import com.examly.springapp.service.StudentService;




@RestController
@RequestMapping("/api/students")
public class StudentController {
    @Autowired
    
     private StudentService studentService;

    @PostMapping
    public ResponseEntity<Student> addStudent(@RequestBody Student student){
        Student savedStudent=studentService.addStudent(student);
        return new ResponseEntity<>(savedStudent,HttpStatus.CREATED);
    }

    @GetMapping

    public ResponseEntity<List<Student>> getAllStudents(){
        List<Student> students=studentService.getAllStudents();
        if(students.isEmpty()){
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>(students,HttpStatus.OK);
    }

    @GetMapping("/{id}")

    public ResponseEntity<Student> getStudentById(@PathVariable Long id){
       return studentService.getStudentById(id)
       .map(student->new ResponseEntity<>(student,HttpStatus.OK))
       .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @PutMapping("/{id}")

    public ResponseEntity<Student> updateStudent(@PathVariable Long id,@RequestBody Student student){
        if(!studentService.getStudentById(id).isPresent()){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        Student updatedStudent=studentService.updateStudent(id,student);
        return new ResponseEntity<>(updatedStudent,HttpStatus.OK);
    }

    @GetMapping("/email/{email}")
    public ResponseEntity<Student> getStudentByEmail(@PathVariable String email){
        return studentService.getStudentByEmail(email)
        .map(student->new ResponseEntity<>(student,HttpStatus.OK))
        .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
     }
 


    
    
    
    
}
