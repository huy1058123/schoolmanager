package com.example.schoolmanager.service;
import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.example.schoolmanager.model.Student;
import com.example.schoolmanager.repository.StudentRepository;

@Service
public class StudentService {

    private final StudentRepository repo;

    public StudentService(StudentRepository repo) {
        this.repo = repo;
    }

    public List<Student> getAll() {
        return repo.findAll();
    }

    public Student getById(UUID id) {
        return repo.findById(id).orElse(null);
    }

    public List<Student> searchByName(String name) {
        return repo.findByNameContainingIgnoreCase(name);
    }

    public Student create(Student student) {
        return repo.save(student);   // UUID tự sinh ở đây
    }

    public Student update(UUID id, Student student) {
        Student old = getById(id);
        if (old == null) return null;

        old.setName(student.getName());
        old.setEmail(student.getEmail());

        return repo.save(old);
    }

    public void delete(UUID id) {
        repo.deleteById(id);
    }
}