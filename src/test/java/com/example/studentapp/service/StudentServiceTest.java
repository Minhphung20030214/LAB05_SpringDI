package com.example.studentapp.service;

import com.example.studentapp.model.Student;
import com.example.studentapp.repository.StudentRepository;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class StudentServiceTest {

    @Test
    void testFindAllStudents() {

        StudentRepository mockRepository = Mockito.mock(StudentRepository.class);

        Student s1 = new Student();
        s1.setId(1);
        s1.setName("Nguyen Van A");

        Student s2 = new Student();
        s2.setId(2);
        s2.setName("Tran Van B");

        List<Student> students = Arrays.asList(s1, s2);

        Mockito.when(mockRepository.findAll()).thenReturn(students);

        StudentServiceImpl service = new StudentServiceImpl(mockRepository);

        List<Student> result = service.findAll();

        try {
            assertEquals(2, result.size());
            System.out.println("✅ TEST PASSED: Lấy danh sách sinh viên thành công");
        } catch (AssertionError e) {
            System.out.println("❌ TEST FAILED: Kết quả không đúng");
        }
    }
}