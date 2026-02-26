package com.example.month1.repositories;

import com.example.month1.models.Attendance;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface AttendanceRepository extends JpaRepository<Attendance, Long> {

    @Query("SELECT a FROM Attendance a WHERE a.enrollment.id = :enrollmentId")
    Optional<Attendance> findByEnrollmentId(@Param("enrollmentId") Long enrollmentId);
}
