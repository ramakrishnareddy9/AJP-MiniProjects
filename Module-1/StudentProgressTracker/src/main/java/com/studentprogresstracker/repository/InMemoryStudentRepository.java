package com.studentprogresstracker.repository;

import com.studentprogresstracker.model.Student;

import java.util.*;

public class InMemoryStudentRepository implements StudentRepository {

    private final Map<String, Student> store = new LinkedHashMap<>();

    @Override
    public void save(Student student) {
        String key = student.getName().toLowerCase();
        if (store.containsKey(key)) {
            throw new IllegalStateException(
                    "Student '" + student.getName() + "' already exists. Use addScore instead.");
        }
        store.put(key, student);
    }

    @Override
    public Optional<Student> findByName(String name) {
        if (name == null)
            return Optional.empty();
        return Optional.ofNullable(store.get(name.trim().toLowerCase()));
    }

    @Override
    public List<Student> findAll() {
        return Collections.unmodifiableList(new ArrayList<>(store.values()));
    }

    @Override
    public boolean exists(String name) {
        if (name == null)
            return false;
        return store.containsKey(name.trim().toLowerCase());
    }

    @Override
    public int count() {
        return store.size();
    }
}
