package com.example.month1.models;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

// Using lombok here
@Entity
@Getter
@Setter
@NoArgsConstructor
public class Course {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Course name must not be blank")
    private String name;

    @Min(value = 1, message = "Credit hours must be at least 1")
    private int creditHours;

    // Lazy load, saves mem
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "professor_id")
    private Professor professor;

    @OneToMany(mappedBy = "course", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Enrollment> enrollments = new ArrayList<>();

    public Course(Long id, String name, int creditHours, Professor professor) {
        this.id = id;
        this.name = name;
        this.creditHours = creditHours;
        this.professor = professor;
    }

    public Course(Long id, String name, int creditHours) {
        this(id, name, creditHours, null);
    }

    @Override
    public String toString() {
        return "Course{id=" + id + ", name='" + name + "', credits=" + creditHours +
                ", professor=" + (professor != null ? professor.getName() : "Unassigned") + '}';
    }
}
