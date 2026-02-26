package com.example.month1.models;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

@Entity
public class TestResult {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "enrollment_id", nullable = false)
    private Enrollment enrollment;

    @NotBlank(message = "Test name must not be blank")
    private String testName;

    @Min(value = 0, message = "Score earned cannot be negative")
    private double scoreEarned;

    @Min(value = 1, message = "Max score must be at least 1")
    private double scoreMax;

    public TestResult() {}

    public TestResult(Long id, Enrollment enrollment, String testName, double scoreEarned, double scoreMax) {
        this.id = id;
        this.enrollment = enrollment;
        this.testName = testName;
        this.scoreEarned = scoreEarned;
        this.scoreMax = scoreMax;
    }

    public double getPercentage() {
        return (scoreEarned / scoreMax) * 100.0;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Enrollment getEnrollment() {
        return enrollment;
    }

    public void setEnrollment(Enrollment enrollment) {
        this.enrollment = enrollment;
    }

    public String getTestName() {
        return testName;
    }

    public void setTestName(String testName) {
        this.testName = testName;
    }

    public double getScoreEarned() {
        return scoreEarned;
    }

    public void setScoreEarned(double scoreEarned) {
        this.scoreEarned = scoreEarned;
    }

    public double getScoreMax() {
        return scoreMax;
    }

    public void setScoreMax(double scoreMax) {
        this.scoreMax = scoreMax;
    }

    @Override
    public String toString() {
        return "TestResult{id=" + id +
                ", enrollment=" + (enrollment != null ? enrollment.getId() : "N/A") +
                ", testName='" + testName + '\'' +
                ", score=" + scoreEarned + "/" + scoreMax +
                " (" + String.format("%.1f", getPercentage()) + "%)}";
    }
}
