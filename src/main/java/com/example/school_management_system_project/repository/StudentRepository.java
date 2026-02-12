package com.example.school_management_system_project.repository;

import com.example.school_management_system_project.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {

    List<Student> findBySchoolId(Long schoolId);

    Optional<Student> findByEmail(String email);

    List<Student> findByGradeLevel(Integer gradeLevel);

    List<Student> findBySchoolIdAndGradeLevel(Long schoolId, Integer gradeLevel);

    boolean existsByEmail(String email);
}