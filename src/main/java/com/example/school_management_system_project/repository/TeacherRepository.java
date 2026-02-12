package com.example.school_management_system_project.repository;

import com.example.school_management_system_project.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {

    // Поиск учеников по школе
    List<Student> findBySchoolId(Long schoolId);

    // Поиск ученика по email
    Optional<Student> findByEmail(String email);

    // Поиск учеников по классу
    List<Student> findByGradeLevel(Integer gradeLevel);

    // Поиск учеников по школе и классу
    List<Student> findBySchoolIdAndGradeLevel(Long schoolId, Integer gradeLevel);

    // Проверка существования по email
    boolean existsByEmail(String email);
}
