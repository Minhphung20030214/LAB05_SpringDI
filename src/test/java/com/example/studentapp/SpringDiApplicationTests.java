package com.example.studentapp;

import com.example.studentapp.service.StudentServiceTest;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class SpringDiApplicationTests {

    @Test
    void contextLoads() {
        StudentServiceTest studentServiceTest = new StudentServiceTest();
    }

}
