package com.Student_grade_tracker.controller;

import com.Student_grade_tracker.dto.StudentRequest;
import com.Student_grade_tracker.dto.StudentSummaryResponse;
import com.Student_grade_tracker.entity.Student;
import com.Student_grade_tracker.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {
    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @PostMapping
    public Student addStudent(@Valid @RequestBody StudentRequest request) {
        return studentService.addStudent(request);
    }

    @GetMapping
    public List<Student> getAllStudent() {
        return studentService.getAllStudents();
    }

    @GetMapping("/{id}")
    public Student getStudentById(@PathVariable Long id) {
        return studentService.getStudentById(id);
    }

    @DeleteMapping("/{id}")
    public String deleteStudent(@PathVariable Long id) {
        studentService.deleteStudent(id);
        return "Student with id " + id + " deleted successfully";
    }

    @GetMapping("/report")
    public StudentSummaryResponse getSummaryReport() {
        return studentService.getSummaryReport();
    }
}