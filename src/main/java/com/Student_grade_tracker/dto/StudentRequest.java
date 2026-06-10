package com.Student_grade_tracker.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public class StudentRequest {
    @NotBlank(message = "Student name is required")
    private String name;
    @Min(value = 0, message = "Score must be a non-negative value")
    @Max(value = 100, message = "score cannot be greater than 100")
    private Double score;

    public StudentRequest() {
    }

    public StudentRequest(String name, Double score) {
        this.name = name;
        this.score = score;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Double getScore() {
        return score;
    }

    public void setScore(Double score) {
        this.score = score;
    }
}
