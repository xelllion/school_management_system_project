package com.example.school_management_system_project.repository;

import com.example.school_management_system_project.entity.Teacher;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TeacherRepository extends JpaRepository<Teacher, Long> {

    List<Teacher> findBySchoolId(Long schoolId);

    List<Teacher> findBySubject(String subject);

    List<Teacher> findBySchoolIdAndSubject(Long schoolId, String subject);
}