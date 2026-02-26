package com.example.month1.models;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Course {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private int creditHours;
    private Long professorId;

    public Course() {}

    public Course(Long id, String name, int creditHours, Long professorId) {
        this.id = id;
        this.name = name;
        this.creditHours = creditHours;
        this.professorId = professorId;
    }

    public Course(Long id, String name, int creditHours) {
        this(id, name, creditHours, null);
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getProfessorId() {
        return professorId;
    }

    public void setProfessorId(Long professorId) {
        this.professorId = professorId;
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
        return "Course{id=" + id + ", name='" + name + "', credits=" + creditHours + ", profId=" + (professorId != null ? professorId : "Unassigned") + '}';
    }}
