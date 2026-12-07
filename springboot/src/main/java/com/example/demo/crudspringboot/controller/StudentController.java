package com.example.demo.crudspringboot.controller;

import com.example.demo.crudspringboot.entity.Student;
import com.example.demo.crudspringboot.service.StudentService;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/*
Create --> post --> /api/students

Read one record --> GET --> /api/students/1

Read all --> Get --> /api/students

update --> PUT  --> /api/students/1

Delete --> DELECTE --> /api/students/1 -->{id}
 */

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private StudentService studentService;

    public StudentController(StudentService studentService){
        this.studentService = studentService;
    }

    // create student
    @PostMapping("/create") //--> /api/students/create  --> we can skip /create also but if we want specific endpoint then we can use
    public String createStudent(@RequestBody Student student){

        System.out.println("Inside Student Controller");
        Student createdStudent = studentService.createStudent(student);
        System.out.println("Exiting Student Contoller");
        return "Student Created";
//        System.out.println(student.getName());
//
//        System.out.println(student.getEmail());
    }

    //read student


    //update student


    //delete student
}
