package com.example.attendance.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Entity @Table(name="attendance_statuses")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class AttendanceStatus {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long attendanceStatusId;
    @NotBlank @Column(nullable=false, unique=true)
    private String statusCode;
    @NotBlank @Column(nullable=false, unique=true)
    private String statusName;
    private String description;
}
