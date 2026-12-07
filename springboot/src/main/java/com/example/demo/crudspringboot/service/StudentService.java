package com.example.demo.crudspringboot.service;

import com.example.demo.crudspringboot.entity.Student;
import com.example.demo.crudspringboot.repositories.StudentRepository;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

//business logic
//store to db

@Service
public class StudentService {

    private StudentRepository studentRepository;
    public StudentService(StudentRepository studentRepository){
        this.studentRepository = studentRepository;
    }

    public Student createStudent(Student studentreq){

        System.out.println("Inside Student service");
        Student studentResp = studentRepository.saveStudent(studentreq);
        System.out.println("Exiting student service");
        return studentResp;
    }

}
