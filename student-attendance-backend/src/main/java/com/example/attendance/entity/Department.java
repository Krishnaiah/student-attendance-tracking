package com.example.attendance.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Entity @Table(name="departments")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Department {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long departmentId;
    @NotBlank @Column(nullable=false, unique=true)
    private String departmentCode;
    @NotBlank @Column(nullable=false, unique=true)
    private String departmentName;
    private String description;
    private Boolean status = true;
}
