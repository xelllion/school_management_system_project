package com.example.school_management_system_project.controller;

import com.example.school_management_system_project.entity.Assignment;
import com.example.school_management_system_project.entity.Student;
import com.example.school_management_system_project.entity.Teacher;
import com.example.school_management_system_project.entity.User;
import com.example.school_management_system_project.service.AssignmentService;
import com.example.school_management_system_project.service.StudentService;
import com.example.school_management_system_project.service.TeacherService;
import com.example.school_management_system_project.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/teacher")
@RequiredArgsConstructor
public class TeacherController {

    private final TeacherService teacherService;
    private final StudentService studentService;
    private final AssignmentService assignmentService;
    private final UserService userService;

    private Long getTeacherId(Authentication authentication) {
        String username = authentication.getName();
        User user = userService.findByUsername(username)
                .orElseThrow(() -> new IllegalStateException("User not found"));
        return user.getEntityId();
    }

    @GetMapping("/dashboard")
    public String dashboard(Authentication authentication, Model model) {
        Long teacherId = getTeacherId(authentication);
        Teacher teacher = teacherService.getTeacherById(teacherId)
                .orElseThrow(() -> new IllegalStateException("Teacher not found"));

        List<Assignment> assignments = assignmentService.getAssignmentsByTeacher(teacherId);
        List<Assignment> ungradedAssignments = assignmentService.getUngradedAssignments(teacherId);

        model.addAttribute("teacher", teacher);
        model.addAttribute("totalAssignments", assignments.size());
        model.addAttribute("ungradedCount", ungradedAssignments.size());
        model.addAttribute("recentAssignments", assignments.stream().limit(5).toList());

        return "teacher/dashboard";
    }

    @GetMapping("/students")
    public String studentsList(Authentication authentication, Model model) {
        Long teacherId = getTeacherId(authentication);
        Teacher teacher = teacherService.getTeacherById(teacherId)
                .orElseThrow(() -> new IllegalStateException("Teacher not found"));

        List<Student> students = studentService.getStudentsBySchool(teacher.getSchool().getId());

        model.addAttribute("students", students);
        model.addAttribute("teacher", teacher);

        return "teacher/students-list";
    }

    @GetMapping("/assignments")
    public String assignmentsList(Authentication authentication, Model model) {
        Long teacherId = getTeacherId(authentication);
        List<Assignment> assignments = assignmentService.getAssignmentsByTeacher(teacherId);

        model.addAttribute("assignments", assignments);

        return "teacher/assignments-list";
    }

    @GetMapping("/assignment/new")
    public String newAssignmentForm(Authentication authentication, Model model) {
        Long teacherId = getTeacherId(authentication);
        Teacher teacher = teacherService.getTeacherById(teacherId)
                .orElseThrow(() -> new IllegalStateException("Teacher not found"));

        List<Student> students = studentService.getStudentsBySchool(teacher.getSchool().getId());

        model.addAttribute("assignment", new Assignment());
        model.addAttribute("students", students);

        return "teacher/assignment-form";
    }

    @PostMapping("/assignment/save")
    public String saveAssignment(@Valid @ModelAttribute("assignment") Assignment assignment,
                                 BindingResult result,
                                 @RequestParam("studentId") Long studentId,
                                 Authentication authentication,
                                 Model model,
                                 RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            Long teacherId = getTeacherId(authentication);
            Teacher teacher = teacherService.getTeacherById(teacherId)
                    .orElseThrow(() -> new IllegalStateException("Teacher not found"));

            model.addAttribute("students", studentService.getStudentsBySchool(teacher.getSchool().getId()));
            return "teacher/assignment-form";
        }

        try {
            Long teacherId = getTeacherId(authentication);

            if (assignment.getId() == null) {
                assignmentService.createAssignment(assignment, studentId, teacherId);
                redirectAttributes.addFlashAttribute("success", "Assignment created successfully!");
            } else {
                assignmentService.updateAssignment(assignment.getId(), assignment);
                redirectAttributes.addFlashAttribute("success", "Assignment updated successfully!");
            }
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }

        return "redirect:/teacher/assignments";
    }

    @GetMapping("/assignment/edit/{id}")
    public String editAssignmentForm(@PathVariable Long id,
                                     Authentication authentication,
                                     Model model,
                                     RedirectAttributes redirectAttributes) {
        Assignment assignment = assignmentService.getAssignmentById(id).orElse(null);

        if (assignment == null) {
            redirectAttributes.addFlashAttribute("error", "Assignment not found!");
            return "redirect:/teacher/assignments";
        }

        Long teacherId = getTeacherId(authentication);

        if (!assignment.getTeacher().getId().equals(teacherId)) {
            redirectAttributes.addFlashAttribute("error", "Access denied!");
            return "redirect:/teacher/assignments";
        }

        Teacher teacher = teacherService.getTeacherById(teacherId)
                .orElseThrow(() -> new IllegalStateException("Teacher not found"));

        model.addAttribute("assignment", assignment);
        model.addAttribute("students", studentService.getStudentsBySchool(teacher.getSchool().getId()));

        return "teacher/assignment-form";
    }

    @GetMapping("/assignment/delete/{id}")
    public String deleteAssignment(@PathVariable Long id,
                                   Authentication authentication,
                                   RedirectAttributes redirectAttributes) {
        try {
            Assignment assignment = assignmentService.getAssignmentById(id)
                    .orElseThrow(() -> new IllegalArgumentException("Assignment not found"));

            Long teacherId = getTeacherId(authentication);

            if (!assignment.getTeacher().getId().equals(teacherId)) {
                redirectAttributes.addFlashAttribute("error", "Access denied!");
                return "redirect:/teacher/assignments";
            }

            assignmentService.deleteAssignment(id);
            redirectAttributes.addFlashAttribute("success", "Assignment deleted successfully!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }

        return "redirect:/teacher/assignments";
    }

    @GetMapping("/assignment/grade/{id}")
    public String gradeAssignmentForm(@PathVariable Long id,
                                      Authentication authentication,
                                      Model model,
                                      RedirectAttributes redirectAttributes) {
        Assignment assignment = assignmentService.getAssignmentById(id).orElse(null);

        if (assignment == null) {
            redirectAttributes.addFlashAttribute("error", "Assignment not found!");
            return "redirect:/teacher/assignments";
        }

        Long teacherId = getTeacherId(authentication);

        if (!assignment.getTeacher().getId().equals(teacherId)) {
            redirectAttributes.addFlashAttribute("error", "Access denied!");
            return "redirect:/teacher/assignments";
        }

        model.addAttribute("assignment", assignment);

        return "teacher/grade-form";
    }

    @PostMapping("/assignment/grade/{id}")
    public String gradeAssignment(@PathVariable Long id,
                                  @RequestParam("grade") Integer grade,
                                  RedirectAttributes redirectAttributes) {
        try {
            assignmentService.setGrade(id, grade);
            redirectAttributes.addFlashAttribute("success", "Grade assigned successfully!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }

        return "redirect:/teacher/assignments";
    }
}