package com.example.attendance.repository;

import com.example.attendance.entity.SubjectAllocation;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SubjectAllocationRepository extends JpaRepository<SubjectAllocation, Long> {
}
