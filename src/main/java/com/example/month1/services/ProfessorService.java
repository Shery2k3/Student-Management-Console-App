package com.example.month1.services;

import com.example.month1.interfaces.ProfessorRepository;
import com.example.month1.models.Professor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProfessorService {
    private final ProfessorRepository repository;

    public ProfessorService(ProfessorRepository repository) {
        this.repository = repository;
    }

    public Professor registerProfessor(String name, String email) {
        if (!email.contains("@")) throw new IllegalArgumentException("Email is not valid.");

        Professor newProf = new Professor(null, name, email);
        repository.save(newProf);
        return newProf;
    }

    public List<Professor> getAllProfessors() {
        return repository.getAll();
    }

    public Optional<Professor> findProfessorById(Long id) {
        return repository.findById(id);
    }

    public Professor updateProfessor(Long id, String name, String email) {
        if (!email.contains("@")) throw new IllegalArgumentException("Email is not valid.");

        Optional<Professor> existing = repository.findById(id);
        if (existing.isEmpty()) return null;

        return repository.update(id, name, email);
    }

    public boolean deleteProfessor(Long id) {
        Optional<Professor> existing = repository.findById(id);
        if (existing.isEmpty()) return false;

        repository.delete(id);
        return true;
    }

}
