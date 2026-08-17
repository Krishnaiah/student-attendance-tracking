package com.example.attendance.controller;

import com.example.attendance.entity.ClassSection;
import com.example.attendance.repository.ClassSectionRepository;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/classes")
@CrossOrigin(origins = "*")
public class ClassSectionController {
    private final ClassSectionRepository repository;
    public ClassSectionController(ClassSectionRepository repository) { this.repository = repository; }

    @PostMapping
    public ResponseEntity<ClassSection> create(@RequestBody ClassSection value) {
        return ResponseEntity.status(HttpStatus.CREATED).body(repository.save(value));
    }

    @GetMapping
    public List<ClassSection> getAll() { return repository.findAll(); }

    @GetMapping("/{id}")
    public ResponseEntity<ClassSection> getById(@PathVariable Long id) {
        return repository.findById(id).map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<ClassSection> update(@PathVariable Long id, @RequestBody ClassSection value) {
        if (!repository.existsById(id)) return ResponseEntity.notFound().build();
        value.setClassId(id);
        return ResponseEntity.ok(repository.save(value));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (!repository.existsById(id)) return ResponseEntity.notFound().build();
        repository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
