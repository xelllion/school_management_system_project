package com.example.school_management_system_project.config;

import com.example.school_management_system_project.entity.*;
import com.example.school_management_system_project.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
@RequiredArgsConstructor
public class DataLoader implements CommandLineRunner {

    private final SchoolRepository schoolRepository;
    private final TeacherRepository teacherRepository;
    private final StudentRepository studentRepository;
    private final AssignmentRepository assignmentRepository;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {

        if (schoolRepository.count() > 0) {
            System.out.println("Data already exists. Skipping DataLoader...");
            return;
        }

        System.out.println("Loading test data...");

        // ========== ШКОЛЫ ==========
        School school1 = new School();
        school1.setName("Springfield High School");
        school1.setAddress("742 Evergreen Terrace, Springfield");
        schoolRepository.save(school1);

        School school2 = new School();
        school2.setName("Riverside Academy");
        school2.setAddress("123 River Road, Riverside");
        schoolRepository.save(school2);

        System.out.println("✓ Created 2 schools");

        // ========== УЧИТЕЛЯ ==========
        Teacher teacher1 = new Teacher();
        teacher1.setFirstName("John");
        teacher1.setLastName("Smith");
        teacher1.setSubject("Mathematics");
        teacher1.setSchool(school1);
        teacherRepository.save(teacher1);

        Teacher teacher2 = new Teacher();
        teacher2.setFirstName("Emily");
        teacher2.setLastName("Johnson");
        teacher2.setSubject("Physics");
        teacher2.setSchool(school1);
        teacherRepository.save(teacher2);

        Teacher teacher3 = new Teacher();
        teacher3.setFirstName("Michael");
        teacher3.setLastName("Brown");
        teacher3.setSubject("English Literature");
        teacher3.setSchool(school2);
        teacherRepository.save(teacher3);

        System.out.println("✓ Created 3 teachers");

        // ========== УЧЕНИКИ ==========
        Student student1 = new Student();
        student1.setFirstName("Alice");
        student1.setLastName("Williams");
        student1.setEmail("alice.williams@student.com");
        student1.setGradeLevel(10);
        student1.setSchool(school1);
        studentRepository.save(student1);

        Student student2 = new Student();
        student2.setFirstName("Bob");
        student2.setLastName("Davis");
        student2.setEmail("bob.davis@student.com");
        student2.setGradeLevel(11);
        student2.setSchool(school1);
        studentRepository.save(student2);

        Student student3 = new Student();
        student3.setFirstName("Charlie");
        student3.setLastName("Miller");
        student3.setEmail("charlie.miller@student.com");
        student3.setGradeLevel(10);
        student3.setSchool(school1);
        studentRepository.save(student3);

        Student student4 = new Student();
        student4.setFirstName("Diana");
        student4.setLastName("Garcia");
        student4.setEmail("diana.garcia@student.com");
        student4.setGradeLevel(9);
        student4.setSchool(school2);
        studentRepository.save(student4);

        System.out.println("✓ Created 4 students");

        // ========== ПОЛЬЗОВАТЕЛИ ==========

        User adminUser = new User();
        adminUser.setUsername("admin");
        adminUser.setPassword(passwordEncoder.encode("admin123"));
        adminUser.setEmail("admin@school.com");
        adminUser.setRole(Role.ADMIN);
        adminUser.setEnabled(true);
        adminUser.setEntityId(null);
        userRepository.save(adminUser);

        User teacherUser1 = new User();
        teacherUser1.setUsername("teacher");
        teacherUser1.setPassword(passwordEncoder.encode("teacher123"));
        teacherUser1.setEmail("john.smith@teacher.com");
        teacherUser1.setRole(Role.TEACHER);
        teacherUser1.setEnabled(true);
        teacherUser1.setEntityId(teacher1.getId());
        userRepository.save(teacherUser1);

        User teacherUser2 = new User();
        teacherUser2.setUsername("teacher2");
        teacherUser2.setPassword(passwordEncoder.encode("teacher123"));
        teacherUser2.setEmail("emily.johnson@teacher.com");
        teacherUser2.setRole(Role.TEACHER);
        teacherUser2.setEnabled(true);
        teacherUser2.setEntityId(teacher2.getId());
        userRepository.save(teacherUser2);

        User studentUser1 = new User();
        studentUser1.setUsername("student");
        studentUser1.setPassword(passwordEncoder.encode("student123"));
        studentUser1.setEmail("alice.williams@student.com");
        studentUser1.setRole(Role.STUDENT);
        studentUser1.setEnabled(true);
        studentUser1.setEntityId(student1.getId());
        userRepository.save(studentUser1);

        User studentUser2 = new User();
        studentUser2.setUsername("student2");
        studentUser2.setPassword(passwordEncoder.encode("student123"));
        studentUser2.setEmail("bob.davis@student.com");
        studentUser2.setRole(Role.STUDENT);
        studentUser2.setEnabled(true);
        studentUser2.setEntityId(student2.getId());
        userRepository.save(studentUser2);

        System.out.println("✓ Created 5 users");

        // ========== ЗАДАНИЯ ==========

        Assignment assignment1 = new Assignment();
        assignment1.setTitle("Algebra Homework Chapter 5");
        assignment1.setDescription("Complete exercises 1-20 on page 142.");
        assignment1.setDeadline(LocalDate.now().plusDays(7));
        assignment1.setCompleted(false);
        assignment1.setStudent(student1);
        assignment1.setTeacher(teacher1);
        assignmentRepository.save(assignment1);

        Assignment assignment2 = new Assignment();
        assignment2.setTitle("Geometry Quiz Preparation");
        assignment2.setDescription("Review chapters 3-4.");
        assignment2.setDeadline(LocalDate.now().plusDays(3));
        assignment2.setCompleted(true);
        assignment2.setGrade(95);
        assignment2.setStudent(student1);
        assignment2.setTeacher(teacher1);
        assignmentRepository.save(assignment2);

        Assignment assignment3 = new Assignment();
        assignment3.setTitle("Physics Lab Report");
        assignment3.setDescription("Write lab report on Newton's Laws.");
        assignment3.setDeadline(LocalDate.now().plusDays(10));
        assignment3.setCompleted(false);
        assignment3.setStudent(student1);
        assignment3.setTeacher(teacher2);
        assignmentRepository.save(assignment3);

        Assignment assignment4 = new Assignment();
        assignment4.setTitle("Calculus Problem Set");
        assignment4.setDescription("Solve problems 1-15.");
        assignment4.setDeadline(LocalDate.now().plusDays(5));
        assignment4.setCompleted(false);
        assignment4.setStudent(student2);
        assignment4.setTeacher(teacher1);
        assignmentRepository.save(assignment4);

        Assignment assignment5 = new Assignment();
        assignment5.setTitle("Statistics Project");
        assignment5.setDescription("Complete data analysis project.");
        assignment5.setDeadline(LocalDate.now().minusDays(2));
        assignment5.setCompleted(false);
        assignment5.setStudent(student2);
        assignment5.setTeacher(teacher1);
        assignmentRepository.save(assignment5);

        Assignment assignment6 = new Assignment();
        assignment6.setTitle("Thermodynamics Essay");
        assignment6.setDescription("Write 500-word essay.");
        assignment6.setDeadline(LocalDate.now().plusDays(14));
        assignment6.setCompleted(false);
        assignment6.setStudent(student3);
        assignment6.setTeacher(teacher2);
        assignmentRepository.save(assignment6);

        System.out.println("✓ Created 6 assignments");

        System.out.println("\n==============================================");
        System.out.println("✅ Test data loaded successfully!");
        System.out.println("==============================================");
        System.out.println("\n📝 LOGIN CREDENTIALS:");
        System.out.println("-----------------------------------");
        System.out.println("👨‍💼 ADMIN:   admin / admin123");
        System.out.println("👨‍🏫 TEACHER: teacher / teacher123");
        System.out.println("👨‍🎓 STUDENT: student / student123");
        System.out.println("==============================================\n");
    }
}