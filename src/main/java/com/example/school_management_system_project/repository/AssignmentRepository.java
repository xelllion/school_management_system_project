package com.example.school_management_system_project.repository;

import com.example.school_management_system_project.entity.Assignment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface AssignmentRepository extends JpaRepository<Assignment, Long> {

    List<Assignment> findByStudentId(Long studentId);

    List<Assignment> findByTeacherId(Long teacherId);

    List<Assignment> findByStudentIdAndCompleted(Long studentId, boolean completed);

    List<Assignment> findByDeadlineBefore(LocalDate date);

    @Query("SELECT a FROM Assignment a WHERE a.student.id = ?1 AND a.completed = false AND a.deadline < CURRENT_DATE")
    List<Assignment> findOverdueAssignmentsByStudent(Long studentId);

    @Query("SELECT a FROM Assignment a WHERE a.teacher.id = ?1 AND a.grade IS NULL")
    List<Assignment> findUngradedAssignmentsByTeacher(Long teacherId);
}