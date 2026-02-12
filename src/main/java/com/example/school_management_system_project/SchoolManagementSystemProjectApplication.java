package com.example.school_management_system_project;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SchoolManagementSystemProjectApplication {

    public static void main(String[] args) {
        SpringApplication.run(SchoolManagementSystemProjectApplication.class, args);
        System.out.println("==============================================");
        System.out.println("School Management System Started Successfully!");
        System.out.println("Access at: http://localhost:8080");
        System.out.println("==============================================");
    }
}