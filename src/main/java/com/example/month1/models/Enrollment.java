package com.example.month1.models;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class Enrollment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "student_id", nullable = false)
    private Student student;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "course_id", nullable = false)
    private Course course;

    private String semester;

    private Double attendancePercentage;

    @OneToMany(mappedBy = "enrollment", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<TestResult> testResults = new ArrayList<>();

    public Enrollment(Long id, Student student, Course course) {
        this.id = id;
        this.student = student;
        this.course = course;
    }

    @Override
    public String toString() {
        return "Enrollment{id=" + id +
                ", student=" + (student != null ? student.getName() + " (id=" + student.getId() + ")" : "N/A") +
                ", course=" + (course != null ? course.getName() + " (id=" + course.getId() + ")" : "N/A") +
                ", semester='" + (semester != null ? semester : "N/A") + "'" +
                ", attendance=" + (attendancePercentage != null ? attendancePercentage + "%" : "N/A") + "}";
    }
}
