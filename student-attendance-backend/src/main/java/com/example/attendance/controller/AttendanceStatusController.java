package com.example.attendance.controller;

import com.example.attendance.entity.AttendanceStatus;
import com.example.attendance.repository.AttendanceStatusRepository;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/attendance-statuses")
@CrossOrigin(origins = "*")
public class AttendanceStatusController {
    private final AttendanceStatusRepository repository;
    public AttendanceStatusController(AttendanceStatusRepository repository) { this.repository = repository; }

    @PostMapping
    public ResponseEntity<AttendanceStatus> create(@RequestBody AttendanceStatus value) {
        return ResponseEntity.status(HttpStatus.CREATED).body(repository.save(value));
    }

    @GetMapping
    public List<AttendanceStatus> getAll() { return repository.findAll(); }

    @GetMapping("/{id}")
    public ResponseEntity<AttendanceStatus> getById(@PathVariable Long id) {
        return repository.findById(id).map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<AttendanceStatus> update(@PathVariable Long id, @RequestBody AttendanceStatus value) {
        if (!repository.existsById(id)) return ResponseEntity.notFound().build();
        value.setAttendanceStatusId(id);
        return ResponseEntity.ok(repository.save(value));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (!repository.existsById(id)) return ResponseEntity.notFound().build();
        repository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
