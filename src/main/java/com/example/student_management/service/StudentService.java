package com.example.student_management.service;


import com.example.student_management.exception.StudentNotFoundException;
import com.example.student_management.model.Student;
import com.example.student_management.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

@Service
public class StudentService {

    private final StudentRepository repo;

    public StudentService(StudentRepository repo) {
        this.repo = repo;
    }

    public List<Student> getAllStudents() {
        return repo.findAll();
    }

    public Student getStudentById(int id) {
        return repo.findById(id)
                .orElseThrow(() -> new StudentNotFoundException(id));
    }

    public Student addStudent(Student student) {
        student.setId(null); // JPA auto-generates ID
        return repo.save(student);
    }

    public Student updateStudent(int id, Student updated) {
        Student existing = getStudentById(id); // throws if not found
        existing.setName(updated.getName());
        existing.setEmail(updated.getEmail());
        return repo.save(existing);
    }

    public void deleteStudent(int id) {
        if (!repo.existsById(id)) {
            throw new StudentNotFoundException(id);
        }
        repo.deleteById(id);
    }
}

