package com.example.demo;

import com.example.demo.Student;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class DiApplication {

    public static void main(String[] args) {

        ApplicationContext context =
                SpringApplication.run(DiApplication.class, args);

        Student student = context.getBean(Student.class);
        student.study();
    }
}