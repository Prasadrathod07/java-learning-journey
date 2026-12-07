package com.example.demo.crudspringboot.repositories;

import com.example.demo.crudspringboot.entity.Student;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;

@Repository
public class StudentRepository {
    public Student saveStudent(Student studentreq){
        // save to db
        System.out.println("Inside student repository");
        System.out.println("Exiting student repository");
        return null;
    }
}
