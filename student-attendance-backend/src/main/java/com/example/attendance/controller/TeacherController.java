package com.example.attendance.controller;

import com.example.attendance.entity.Teacher;
import com.example.attendance.repository.TeacherRepository;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/teachers")
@CrossOrigin(origins = "*")
public class TeacherController {
    private final TeacherRepository repository;
    public TeacherController(TeacherRepository repository) { this.repository = repository; }

    @PostMapping
    public ResponseEntity<Teacher> create(@RequestBody Teacher value) {
        return ResponseEntity.status(HttpStatus.CREATED).body(repository.save(value));
    }

    @GetMapping
    public List<Teacher> getAll() { return repository.findAll(); }

    @GetMapping("/{id}")
    public ResponseEntity<Teacher> getById(@PathVariable Long id) {
        return repository.findById(id).map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Teacher> update(@PathVariable Long id, @RequestBody Teacher value) {
        if (!repository.existsById(id)) return ResponseEntity.notFound().build();
        value.setTeacherId(id);
        return ResponseEntity.ok(repository.save(value));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (!repository.existsById(id)) return ResponseEntity.notFound().build();
        repository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
