package com.example.attendance.controller;

import com.example.attendance.entity.SubjectAllocation;
import com.example.attendance.repository.SubjectAllocationRepository;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/allocations")
@CrossOrigin(origins = "*")
public class SubjectAllocationController {
    private final SubjectAllocationRepository repository;
    public SubjectAllocationController(SubjectAllocationRepository repository) { this.repository = repository; }

    @PostMapping
    public ResponseEntity<SubjectAllocation> create(@RequestBody SubjectAllocation value) {
        return ResponseEntity.status(HttpStatus.CREATED).body(repository.save(value));
    }

    @GetMapping
    public List<SubjectAllocation> getAll() { return repository.findAll(); }

    @GetMapping("/{id}")
    public ResponseEntity<SubjectAllocation> getById(@PathVariable Long id) {
        return repository.findById(id).map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<SubjectAllocation> update(@PathVariable Long id, @RequestBody SubjectAllocation value) {
        if (!repository.existsById(id)) return ResponseEntity.notFound().build();
        value.setAllocationId(id);
        return ResponseEntity.ok(repository.save(value));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (!repository.existsById(id)) return ResponseEntity.notFound().build();
        repository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
