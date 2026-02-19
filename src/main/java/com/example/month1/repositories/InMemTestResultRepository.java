package com.example.month1.repositories;

import com.example.month1.interfaces.TestResultRepository;
import com.example.month1.models.TestResult;
import org.springframework.stereotype.Repository;

import java.util.*;
import java.util.stream.Collectors;

@Repository
public class InMemTestResultRepository implements TestResultRepository {
    private final Map<Long, TestResult> store = new HashMap<>();
    private Long currentId = 1L;

    @Override
    public void save(TestResult testResult) {
        if (testResult.getId() == null) {
            testResult.setId(currentId++);
        }
        store.put(testResult.getId(), testResult);
    }

    @Override
    public Optional<TestResult> findById(Long id) {
        return Optional.ofNullable(store.get(id));
    }

    @Override
    public List<TestResult> getAll() {
        return new ArrayList<>(store.values());
    }

    @Override
    public void delete(Long id) {
        store.remove(id);
    }

    @Override
    public List<TestResult> findByEnrollmentId(Long enrollmentId) {
        return store.values().stream()
                .filter(t -> t.getEnrollmentId().equals(enrollmentId))
                .collect(Collectors.toList());
    }
}
