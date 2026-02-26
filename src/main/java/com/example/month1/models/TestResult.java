package com.example.month1.models;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class TestResult {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long enrollmentId;
    private String testName;
    private double scoreEarned;
    private double scoreMax;

    public TestResult() {}

    public TestResult(Long id, Long enrollmentId, String testName, double scoreEarned, double scoreMax) {
        this.id = id;
        this.enrollmentId = enrollmentId;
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

    public Long getEnrollmentId() {
        return enrollmentId;
    }

    public void setEnrollmentId(Long enrollmentId) {
        this.enrollmentId = enrollmentId;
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
                ", enrollmentId=" + enrollmentId +
                ", testName='" + testName + '\'' +
                ", score=" + scoreEarned + "/" + scoreMax +
                " (" + String.format("%.1f", getPercentage()) + "%)}";
    }
}
