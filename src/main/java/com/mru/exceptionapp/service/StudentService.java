package com.mru.exceptionapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mru.exceptionapp.entity.Student;
import com.mru.exceptionapp.repository.StudentRepo;

@Service
public class StudentService {
    

    @Autowired
    StudentRepo studentRepo;

    public Student createStudent(Student student){

        return studentRepo.save(student);
    }

    public List<Student> getStudentList(){

        return studentRepo.findAll();
    }


}
