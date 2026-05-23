package com.snpsu.StudentManagementCRUD;

import org.springframework.stereotype.Service;

import java.util.List;

//This class will handle practically all the CRUD Operations
//how by implementation this StudentService
//annotation
@Service
public class StudentService {
    private final StudentRepository repo;
    public StudentService(StudentRepository repo) {
        this.repo = repo;
    }
    public List<Student> getAll(){
        return repo.findAll(); //Equivalent to SELECT*FROM student;
    }
    //Fetch the Student by his id
    public Student getById(Long id){
        return repo.findById(id).orElseThrow(() -> new RuntimeException("Student not found"));
    }
    //this method will save the student into the database
    public void save(Student student){
        repo.save(student);
    }
    //This method will delete student based on his/her ID
    public void delete(Long id){
        repo.deleteById(id);
    }
}
