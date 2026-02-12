package com.example.month1.models;

public class TestResult {
    private Long id;
    private String testName;
    private double scoreEarned;
    private double scoreMax;
//    private double weight;

    public TestResult(Long id, String testName, double scoreEarned, double scoreMax) {
        this.id = id;
        this.testName = testName;
        this.scoreEarned = scoreEarned;
        this.scoreMax = scoreMax;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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
}
