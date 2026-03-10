package com.example.studentapp.service;

import com.example.studentapp.model.Student;
import com.example.studentapp.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentServiceImpl implements StudentService {

    private final StudentRepository repository;

    public StudentServiceImpl(
            @Qualifier("studentRepository") StudentRepository repository) {
        this.repository = repository;
    }

    @Override
    public Student save(Student student) {
        return repository.save(student);
    }

    @Override
    public List<Student> findAll() {
        return repository.findAll();
    }

    @Override
    public List<Student> findByNameContaining(String name) {
        return repository.findByNameContaining(name);
    }

    @Override
    public Student findById(Integer id) {
        return repository.findById(id).orElse(null);
    }

    // UPDATE
    @Override
    public Student update(Integer id, Student student) {
        Student s = repository.findById(id).orElse(null);

        if (s != null) {
            s.setName(student.getName());
            s.setEmail(student.getEmail());
            s.setAge(student.getAge());
            return repository.save(s);
        }

        return null;
    }

    // DELETE
    @Override
    public void delete(Integer id) {
        repository.deleteById(id);
    }
}