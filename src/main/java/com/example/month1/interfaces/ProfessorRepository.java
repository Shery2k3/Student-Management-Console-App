package com.example.month1.interfaces;

import com.example.month1.models.Professor;

import java.util.List;
import java.util.Optional;

public interface ProfessorRepository {
    void save(Professor professor);
    Optional<Professor> findById(Long id);
    List<Professor> getAll();
    void delete(Long id);
    Professor update(Long id, String name, String email);
}
