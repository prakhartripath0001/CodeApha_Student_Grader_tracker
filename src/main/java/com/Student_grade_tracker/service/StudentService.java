package com.Student_grade_tracker.service;

import com.Student_grade_tracker.dto.StudentSummaryResponse;
import com.Student_grade_tracker.entity.Student;
import com.Student_grade_tracker.dto.StudentRequest;
import com.Student_grade_tracker.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {
    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public Student addStudent(StudentRequest request) {
        Student student = new Student();
        student.setName(request.getName());
        student.setScore(request.getScore());

        return studentRepository.save(student);
    }

    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    public Student getStudentById(Long id) {
        if (!studentRepository.existsById(id)) {
            throw new RuntimeException("Student with id " + id + " not found");
        }
        return studentRepository.findById(id).get();
    }

    public void deleteStudent(Long id) {
        if (!studentRepository.existsById(id)) {
            throw new RuntimeException("Student with id " + id + " not found");
        }
        studentRepository.deleteById(id);
    }

    public StudentSummaryResponse getSummaryReport() {
        List<Student> students = studentRepository.findAll();

        if (students.isEmpty()) {
            return new StudentSummaryResponse(0.0, 0.0, 0.0, 0.0);
        }

        double total = 0;
        double highest = students.get(0).getScore();
        double lowest = students.get(0).getScore();


        for (Student student : students) {
            double score = student.getScore();
            total += score;

            if (score > highest) {
                highest = score;
            }

            if (score < lowest) {
                lowest = score;
            }
        }

        double average = total / students.size();

        return new StudentSummaryResponse(
                average,
                highest,
                lowest,
                (double) students.size());
    }

}