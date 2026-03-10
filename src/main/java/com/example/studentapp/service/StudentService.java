package com.example.studentapp.service;

import com.example.studentapp.model.Student;

import java.util.List;

public interface StudentService {

    Student save(Student student);

    List<Student> findAll();

    List<Student> findByNameContaining(String name);

    Student findById(Integer id);

    Student update(Integer id, Student student);

    void delete(Integer id);
}