package com.Student_grade_tracker.dto;

public class StudentSummaryResponse {
    private Double averageScore;
    private Double highestScore;
    private Double lowestScore;
    private Double totalStudent;

    public StudentSummaryResponse() {
    }

    public StudentSummaryResponse(Double averageScore, Double highestScore, Double lowestScore, Double totalStudent) {
        this.averageScore = averageScore;
        this.highestScore = highestScore;
        this.lowestScore = lowestScore;
        this.totalStudent = totalStudent;
    }

    public Double getAverageScore() {
        return averageScore;
    }

    public void setAverageScore(Double averageScore) {
        this.averageScore = averageScore;
    }

    public Double getHighestScore() {
        return highestScore;
    }

    public void setHighestScore(Double highestScore) {
        this.highestScore = highestScore;
    }

    public Double getLowestScore() {
        return lowestScore;
    }

    public void setLowestScore(Double lowestScore) {
        this.lowestScore = lowestScore;
    }

    public Double getTotalStudent() {
        return totalStudent;
    }

    public void setTotalStudent(Double totalStudent) {
        this.totalStudent = totalStudent;
    }
}
