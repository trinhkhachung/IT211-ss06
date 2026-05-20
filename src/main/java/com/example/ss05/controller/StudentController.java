package com.example.ss05.controller;
import com.example.ss05.entity.Student;
import com.example.ss05.repository.StudentRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private final StudentRepository studentRepository;

    public StudentController(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    // GET ALL
    @GetMapping
    public ResponseEntity<List<Student>> getAll() {
        return ResponseEntity.ok(studentRepository.findAll());
    }

    // GET BY ID
    @GetMapping("/{id}")
    public ResponseEntity<Student> getById(@PathVariable Long id) {

        Optional<Student> student = studentRepository.findById(id);

        if(student.isPresent()) {
            return ResponseEntity.ok(student.get());
        }

        return ResponseEntity.notFound().build();
    }

    // POST
    @PostMapping
    public ResponseEntity<Student> create(@RequestBody Student student) {

        student.setId(null);

        Student newStudent = studentRepository.save(student);

        return ResponseEntity.status(201).body(newStudent);
    }

    // PUT
    @PutMapping("/{id}")
    public ResponseEntity<Student> update(
            @PathVariable Long id,
            @RequestBody Student studentData) {

        Optional<Student> optionalStudent = studentRepository.findById(id);

        if(optionalStudent.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        Student student = optionalStudent.get();

        student.setFullName(studentData.getFullName());
        student.setEmail(studentData.getEmail());
        student.setGpa(studentData.getGpa());

        return ResponseEntity.ok(studentRepository.save(student));
    }

    // PATCH
    @PatchMapping("/{id}")
    public ResponseEntity<Student> patch(
            @PathVariable Long id,
            @RequestBody Map<String, Object> data) {

        Optional<Student> optionalStudent = studentRepository.findById(id);

        if(optionalStudent.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        Student student = optionalStudent.get();

        if(data.containsKey("email")) {
            student.setEmail((String) data.get("email"));
        }

        if(data.containsKey("gpa")) {
            student.setGpa(Double.parseDouble(data.get("gpa").toString()));
        }

        return ResponseEntity.ok(studentRepository.save(student));
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {

        Optional<Student> student = studentRepository.findById(id);

        if(student.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        studentRepository.deleteById(id);

        return ResponseEntity.noContent().build();
    }
}