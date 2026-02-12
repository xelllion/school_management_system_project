package com.example.school_management_system_project.service;

import com.example.school_management_system_project.entity.Assignment;
import com.example.school_management_system_project.entity.Student;
import com.example.school_management_system_project.entity.Teacher;
import com.example.school_management_system_project.repository.AssignmentRepository;
import com.example.school_management_system_project.repository.StudentRepository;
import com.example.school_management_system_project.repository.TeacherRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class AssignmentService {

    private final AssignmentRepository assignmentRepository;
    private final StudentRepository studentRepository;
    private final TeacherRepository teacherRepository;

    public List<Assignment> getAllAssignments() {
        return assignmentRepository.findAll();
    }

    public Optional<Assignment> getAssignmentById(Long id) {
        return assignmentRepository.findById(id);
    }

    public Assignment createAssignment(Assignment assignment, Long studentId, Long teacherId) {
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new IllegalArgumentException("Student not found with id: " + studentId));

        Teacher teacher = teacherRepository.findById(teacherId)
                .orElseThrow(() -> new IllegalArgumentException("Teacher not found with id: " + teacherId));

        assignment.setStudent(student);
        assignment.setTeacher(teacher);
        assignment.setCompleted(false);

        return assignmentRepository.save(assignment);
    }

    public Assignment updateAssignment(Long id, Assignment assignmentDetails) {
        Assignment assignment = assignmentRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Assignment not found with id: " + id));

        assignment.setTitle(assignmentDetails.getTitle());
        assignment.setDescription(assignmentDetails.getDescription());
        assignment.setDeadline(assignmentDetails.getDeadline());

        return assignmentRepository.save(assignment);
    }

    public void deleteAssignment(Long id) {
        if (!assignmentRepository.existsById(id)) {
            throw new IllegalArgumentException("Assignment not found with id: " + id);
        }
        assignmentRepository.deleteById(id);
    }

    public Assignment markAsCompleted(Long id) {
        Assignment assignment = assignmentRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Assignment not found with id: " + id));

        assignment.setCompleted(true);
        return assignmentRepository.save(assignment);
    }

    public Assignment setGrade(Long id, Integer grade) {
        if (grade < 0 || grade > 100) {
            throw new IllegalArgumentException("Grade must be between 0 and 100");
        }

        Assignment assignment = assignmentRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Assignment not found with id: " + id));

        assignment.setGrade(grade);
        return assignmentRepository.save(assignment);
    }

    public List<Assignment> getAssignmentsByStudent(Long studentId) {
        return assignmentRepository.findByStudentId(studentId);
    }

    public List<Assignment> getAssignmentsByTeacher(Long teacherId) {
        return assignmentRepository.findByTeacherId(teacherId);
    }

    public List<Assignment> getOverdueAssignments(Long studentId) {
        return assignmentRepository.findOverdueAssignmentsByStudent(studentId);
    }

    public List<Assignment> getUngradedAssignments(Long teacherId) {
        return assignmentRepository.findUngradedAssignmentsByTeacher(teacherId);
    }
}