package com.example.attendance.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;
import java.time.LocalDate;

@Entity @Table(name="students")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Student {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long studentId;
    @NotBlank @Column(nullable=false, unique=true)
    private String studentCode;
    @NotBlank @Column(nullable=false)
    private String firstName;
    private String lastName;
    private LocalDate dateOfBirth;
    private String gender;
    @Email @Column(unique=true)
    private String email;
    private String phone;
    private String address;
    private LocalDate admissionDate;
    @ManyToOne(fetch=FetchType.LAZY) @JoinColumn(name="department_id")
    private Department department;
    private Boolean status = true;
}
