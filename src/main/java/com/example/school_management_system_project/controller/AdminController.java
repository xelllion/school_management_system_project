package com.example.school_management_system_project.controller;

import com.example.school_management_system_project.entity.School;
import com.example.school_management_system_project.entity.Student;
import com.example.school_management_system_project.entity.Teacher;
import com.example.school_management_system_project.service.SchoolService;
import com.example.school_management_system_project.service.StudentService;
import com.example.school_management_system_project.service.TeacherService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/admin")
@RequiredArgsConstructor
public class AdminController {

    private final SchoolService schoolService;
    private final StudentService studentService;
    private final TeacherService teacherService;

    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        model.addAttribute("schools", schoolService.getAllSchools());
        model.addAttribute("totalStudents", studentService.getAllStudents().size());
        model.addAttribute("totalTeachers", teacherService.getAllTeachers().size());
        return "admin/dashboard";
    }

    // ============ ШКОЛЫ ============

    @GetMapping("/school/new")
    public String newSchoolForm(Model model) {
        model.addAttribute("school", new School());
        return "admin/school-form";
    }

    @PostMapping("/school/save")
    public String saveSchool(@Valid @ModelAttribute("school") School school,
                             BindingResult result,
                             RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            return "admin/school-form";
        }

        try {
            if (school.getId() == null) {
                schoolService.createSchool(school);
                redirectAttributes.addFlashAttribute("success", "School created successfully!");
            } else {
                schoolService.updateSchool(school.getId(), school);
                redirectAttributes.addFlashAttribute("success", "School updated successfully!");
            }
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }

        return "redirect:/admin/dashboard";
    }

    @GetMapping("/school/edit/{id}")
    public String editSchoolForm(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
        School school = schoolService.getSchoolById(id).orElse(null);

        if (school == null) {
            redirectAttributes.addFlashAttribute("error", "School not found!");
            return "redirect:/admin/dashboard";
        }

        model.addAttribute("school", school);
        return "admin/school-form";
    }

    @GetMapping("/school/delete/{id}")
    public String deleteSchool(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            schoolService.deleteSchool(id);
            redirectAttributes.addFlashAttribute("success", "School deleted successfully!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Cannot delete school: " + e.getMessage());
        }
        return "redirect:/admin/dashboard";
    }

    // ============ УЧЕНИКИ ============

    @GetMapping("/students")
    public String studentsList(Model model) {
        model.addAttribute("students", studentService.getAllStudents());
        return "admin/students-list";
    }

    @GetMapping("/student/new")
    public String newStudentForm(Model model) {
        model.addAttribute("student", new Student());
        model.addAttribute("schools", schoolService.getAllSchools());
        return "admin/student-form";
    }

    @PostMapping("/student/save")
    public String saveStudent(@Valid @ModelAttribute("student") Student student,
                              BindingResult result,
                              @RequestParam("schoolId") Long schoolId,
                              Model model,
                              RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            model.addAttribute("schools", schoolService.getAllSchools());
            return "admin/student-form";
        }

        try {
            if (student.getId() == null) {
                studentService.createStudent(student, schoolId);
                redirectAttributes.addFlashAttribute("success", "Student created successfully!");
            } else {
                studentService.updateStudent(student.getId(), student);
                redirectAttributes.addFlashAttribute("success", "Student updated successfully!");
            }
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }

        return "redirect:/admin/students";
    }

    @GetMapping("/student/edit/{id}")
    public String editStudentForm(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
        Student student = studentService.getStudentById(id).orElse(null);

        if (student == null) {
            redirectAttributes.addFlashAttribute("error", "Student not found!");
            return "redirect:/admin/students";
        }

        model.addAttribute("student", student);
        model.addAttribute("schools", schoolService.getAllSchools());
        return "admin/student-form";
    }

    @GetMapping("/student/delete/{id}")
    public String deleteStudent(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            studentService.deleteStudent(id);
            redirectAttributes.addFlashAttribute("success", "Student deleted successfully!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Cannot delete student: " + e.getMessage());
        }
        return "redirect:/admin/students";
    }

    // ============ УЧИТЕЛЯ ============

    @GetMapping("/teachers")
    public String teachersList(Model model) {
        model.addAttribute("teachers", teacherService.getAllTeachers());
        return "admin/teachers-list";
    }

    @GetMapping("/teacher/new")
    public String newTeacherForm(Model model) {
        model.addAttribute("teacher", new Teacher());
        model.addAttribute("schools", schoolService.getAllSchools());
        return "admin/teacher-form";
    }

    @PostMapping("/teacher/save")
    public String saveTeacher(@Valid @ModelAttribute("teacher") Teacher teacher,
                              BindingResult result,
                              @RequestParam("schoolId") Long schoolId,
                              Model model,
                              RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            model.addAttribute("schools", schoolService.getAllSchools());
            return "admin/teacher-form";
        }

        try {
            if (teacher.getId() == null) {
                teacherService.createTeacher(teacher, schoolId);
                redirectAttributes.addFlashAttribute("success", "Teacher created successfully!");
            } else {
                teacherService.updateTeacher(teacher.getId(), teacher);
                redirectAttributes.addFlashAttribute("success", "Teacher updated successfully!");
            }
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }

        return "redirect:/admin/teachers";
    }

    @GetMapping("/teacher/edit/{id}")
    public String editTeacherForm(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
        Teacher teacher = teacherService.getTeacherById(id).orElse(null);

        if (teacher == null) {
            redirectAttributes.addFlashAttribute("error", "Teacher not found!");
            return "redirect:/admin/teachers";
        }

        model.addAttribute("teacher", teacher);
        model.addAttribute("schools", schoolService.getAllSchools());
        return "admin/teacher-form";
    }

    @GetMapping("/teacher/delete/{id}")
    public String deleteTeacher(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            teacherService.deleteTeacher(id);
            redirectAttributes.addFlashAttribute("success", "Teacher deleted successfully!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Cannot delete teacher: " + e.getMessage());
        }
        return "redirect:/admin/teachers";
    }
}