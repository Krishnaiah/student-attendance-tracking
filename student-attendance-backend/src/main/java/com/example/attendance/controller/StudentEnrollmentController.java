package com.example.attendance.controller;

import com.example.attendance.entity.StudentEnrollment;
import com.example.attendance.repository.StudentEnrollmentRepository;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/enrollments")
@CrossOrigin(origins = "*")
public class StudentEnrollmentController {
    private final StudentEnrollmentRepository repository;
    public StudentEnrollmentController(StudentEnrollmentRepository repository) { this.repository = repository; }

    @PostMapping
    public ResponseEntity<StudentEnrollment> create(@RequestBody StudentEnrollment value) {
        return ResponseEntity.status(HttpStatus.CREATED).body(repository.save(value));
    }

    @GetMapping
    public List<StudentEnrollment> getAll() { return repository.findAll(); }

    @GetMapping("/{id}")
    public ResponseEntity<StudentEnrollment> getById(@PathVariable Long id) {
        return repository.findById(id).map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<StudentEnrollment> update(@PathVariable Long id, @RequestBody StudentEnrollment value) {
        if (!repository.existsById(id)) return ResponseEntity.notFound().build();
        value.setEnrollmentId(id);
        return ResponseEntity.ok(repository.save(value));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (!repository.existsById(id)) return ResponseEntity.notFound().build();
        repository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
