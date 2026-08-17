package com.example.attendance.controller;

import com.example.attendance.entity.StudentAttendance;
import com.example.attendance.repository.StudentAttendanceRepository;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/attendance")
@CrossOrigin(origins = "*")
public class StudentAttendanceController {
    private final StudentAttendanceRepository repository;
    public StudentAttendanceController(StudentAttendanceRepository repository) { this.repository = repository; }

    @PostMapping
    public ResponseEntity<StudentAttendance> create(@RequestBody StudentAttendance value) {
        return ResponseEntity.status(HttpStatus.CREATED).body(repository.save(value));
    }

    @GetMapping
    public List<StudentAttendance> getAll() { return repository.findAll(); }

    @GetMapping("/{id}")
    public ResponseEntity<StudentAttendance> getById(@PathVariable Long id) {
        return repository.findById(id).map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<StudentAttendance> update(@PathVariable Long id, @RequestBody StudentAttendance value) {
        if (!repository.existsById(id)) return ResponseEntity.notFound().build();
        value.setAttendanceId(id);
        return ResponseEntity.ok(repository.save(value));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (!repository.existsById(id)) return ResponseEntity.notFound().build();
        repository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
