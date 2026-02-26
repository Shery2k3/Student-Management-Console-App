package com.example.month1.models;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class Attendance {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "enrollment_id", nullable = false, unique = true)
    private Enrollment enrollment;

    private Double percentage;

    public Attendance(Enrollment enrollment, Double percentage) {
        this.enrollment = enrollment;
        this.percentage = percentage;
    }

    @Override
    public String toString() {
        return "Attendance{id=" + id +
                ", enrollmentId=" + (enrollment != null ? enrollment.getId() : "N/A") +
                ", percentage=" + (percentage != null ? percentage + "%" : "N/A") + "}";
    }
}
