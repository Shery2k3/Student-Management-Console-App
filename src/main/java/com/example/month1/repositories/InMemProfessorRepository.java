package com.example.month1.repositories;

import com.example.month1.interfaces.ProfessorRepository;
import com.example.month1.models.Professor;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class InMemProfessorRepository implements ProfessorRepository {
    private final Map<Long, Professor> store = new HashMap<>();
    private Long currentId = 1L;


    @Override
    public void save(Professor professor) {
        if (professor.getId() == null) {
            professor.setId(currentId++);
        }
        store.put(professor.getId(), professor);
    }

    @Override
    public Optional<Professor> findById(Long id) {
        return Optional.ofNullable(store.get(id));
    }

    @Override
    public List<Professor> getAll() {
        return new ArrayList<>(store.values());
    }

    @Override
    public void delete(Long id) {
        store.remove(id);
    }

    @Override
    public Professor update(Long id, String name, String email) {
        Professor existingProfessor = store.get(id);
        if (existingProfessor == null) {
            return null;
        }
        existingProfessor.setName(name);
        existingProfessor.setEmail(email);
        return existingProfessor;
    }
}
