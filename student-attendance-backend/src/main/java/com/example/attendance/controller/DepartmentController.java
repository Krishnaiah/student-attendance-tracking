package com.example.attendance.controller;

import com.example.attendance.entity.Department;
import com.example.attendance.repository.DepartmentRepository;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/departments")
@CrossOrigin(origins = "*")
public class DepartmentController {
    private final DepartmentRepository repository;
    public DepartmentController(DepartmentRepository repository) { this.repository = repository; }

    @PostMapping
    public ResponseEntity<Department> create(@RequestBody Department value) {
        return ResponseEntity.status(HttpStatus.CREATED).body(repository.save(value));
    }

    @GetMapping
    public List<Department> getAll() { return repository.findAll(); }

    @GetMapping("/{id}")
    public ResponseEntity<Department> getById(@PathVariable Long id) {
        return repository.findById(id).map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Department> update(@PathVariable Long id, @RequestBody Department value) {
        if (!repository.existsById(id)) return ResponseEntity.notFound().build();
        value.setDepartmentId(id);
        return ResponseEntity.ok(repository.save(value));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (!repository.existsById(id)) return ResponseEntity.notFound().build();
        repository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
