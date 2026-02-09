package com.example.month1.models;

public class Course {
    private Long id;
    private String name;
    private int creditHours;
    
    public Course(Long id, String name, int creditHours) {
        this.id = id;
        this.name = name;
        this.creditHours = creditHours;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getCreditHours() {
        return creditHours;
    }

    public void setCreditHours(int creditHours) {
        this.creditHours = creditHours;
    }

    @Override
    public String toString() {
        return "Course{id=" + id + ", name='" + name + "', creditsHours=" + creditHours + '}';
    }
}
