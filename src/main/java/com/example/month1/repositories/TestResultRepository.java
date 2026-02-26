package com.example.month1.repositories;

import com.example.month1.models.TestResult;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TestResultRepository extends JpaRepository<TestResult, Long> {
    List<TestResult> findByEnrollmentId(Long enrollmentId);

    @Query("SELECT tr FROM TestResult tr JOIN FETCH tr.enrollment e JOIN FETCH e.student JOIN FETCH e.course")
    List<TestResult> findAllWithDetails();

    @Query("SELECT tr FROM TestResult tr JOIN FETCH tr.enrollment e JOIN FETCH e.student JOIN FETCH e.course WHERE e.id = :enrollmentId")
    List<TestResult> findByEnrollmentIdWithDetails(@Param("enrollmentId") Long enrollmentId);
}
