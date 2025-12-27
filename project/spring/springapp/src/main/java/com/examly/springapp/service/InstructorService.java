package com.examly.springapp.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Instructor;
import com.examly.springapp.repository.InstructorRepo;
@Service
public class InstructorService {
    @Autowired
    
    private  InstructorRepo instructorRepo;
    public InstructorService(InstructorRepo instructorRepo){
        this.instructorRepo=instructorRepo;
    }
 

public Instructor testAddInstructor(Instructor instructor){
    return instructorRepo.save(instructor);
}

public List<Instructor>testGetAllInstructors(){
   return instructorRepo.findAll();
 }

public Optional<Instructor>testGetInstructorById(Long id){
    return instructorRepo.findById(id);
}

public Instructor testUpdateInstructor(Long id,Instructor instructor){
    instructor.setInstructorId(id);
    return instructorRepo.save(instructor);
}

public Page<Instructor> testGetAllInstructors(Pageable pageable){
    return instructorRepo.findAll(pageable);
}

public void deleteInstructor(Long id){
    instructorRepo.deleteById(id);
}

public List<Instructor> getInstructorBySpecialization(String specialization){
    return instructorRepo.findBySpecializationIgnoreCase(specialization);

}
    
}
