package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Student {

    private Laptop laptop;

    public Student() {
        System.out.println("Student object created");
    }

    @Autowired
    public void setLaptop(Laptop laptop) {
        System.out.println("Setter injection happening...");
        this.laptop = laptop;
    }

    public void study() {
        System.out.println("Student is studying...");
        laptop.compile();
    }
}