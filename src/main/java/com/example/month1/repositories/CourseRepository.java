package com.example.month1.repositories;

import com.example.month1.models.Course;
import com.example.month1.models.Professor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CourseRepository extends JpaRepository<Course, Long> {
    List<Course> findByProfessor(Professor professor);

    @Query("SELECT c FROM Course c LEFT JOIN FETCH c.professor WHERE c.id = :id")
    Optional<Course> findByIdWithProfessor(@Param("id") Long id);

    @Query("SELECT c FROM Course c LEFT JOIN FETCH c.professor")
    List<Course> findAllWithProfessor();

}
