package com.example.school_management_system_project.controller;

import com.example.school_management_system_project.entity.Assignment;
import com.example.school_management_system_project.entity.Student;
import com.example.school_management_system_project.entity.User;
import com.example.school_management_system_project.service.AssignmentService;
import com.example.school_management_system_project.service.StudentService;
import com.example.school_management_system_project.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/student")
@RequiredArgsConstructor
public class StudentController {

    private final StudentService studentService;
    private final AssignmentService assignmentService;
    private final UserService userService;

    private Long getStudentId(Authentication authentication) {
        String username = authentication.getName();
        User user = userService.findByUsername(username)
                .orElseThrow(() -> new IllegalStateException("User not found"));
        return user.getEntityId();
    }

    @GetMapping("/assignments")
    public String assignmentsList(Authentication authentication, Model model) {
        Long studentId = getStudentId(authentication);
        Student student = studentService.getStudentById(studentId)
                .orElseThrow(() -> new IllegalStateException("Student not found"));

        List<Assignment> allAssignments = assignmentService.getAssignmentsByStudent(studentId);
        List<Assignment> overdueAssignments = assignmentService.getOverdueAssignments(studentId);

        long completedCount = allAssignments.stream()
                .filter(Assignment::isCompleted)
                .count();

        model.addAttribute("student", student);
        model.addAttribute("assignments", allAssignments);
        model.addAttribute("overdueCount", overdueAssignments.size());
        model.addAttribute("completedCount", completedCount);
        model.addAttribute("totalCount", allAssignments.size());

        return "student/assignments";
    }

    @GetMapping("/assignment/complete/{id}")
    public String completeAssignment(@PathVariable Long id,
                                     Authentication authentication,
                                     RedirectAttributes redirectAttributes) {
        try {
            Assignment assignment = assignmentService.getAssignmentById(id)
                    .orElseThrow(() -> new IllegalArgumentException("Assignment not found"));

            Long studentId = getStudentId(authentication);

            if (!assignment.getStudent().getId().equals(studentId)) {
                redirectAttributes.addFlashAttribute("error", "Access denied!");
                return "redirect:/student/assignments";
            }

            assignmentService.markAsCompleted(id);
            redirectAttributes.addFlashAttribute("success", "Assignment marked as completed!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }

        return "redirect:/student/assignments";
    }

    @GetMapping("/assignment/view/{id}")
    public String viewAssignment(@PathVariable Long id,
                                 Authentication authentication,
                                 Model model,
                                 RedirectAttributes redirectAttributes) {
        Assignment assignment = assignmentService.getAssignmentById(id).orElse(null);

        if (assignment == null) {
            redirectAttributes.addFlashAttribute("error", "Assignment not found!");
            return "redirect:/student/assignments";
        }

        Long studentId = getStudentId(authentication);

        if (!assignment.getStudent().getId().equals(studentId)) {
            redirectAttributes.addFlashAttribute("error", "Access denied!");
            return "redirect:/student/assignments";
        }

        model.addAttribute("assignment", assignment);

        return "student/assignment-details";
    }
}