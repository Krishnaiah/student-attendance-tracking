package com.example.attendance.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

@Entity @Table(name="teachers")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Teacher {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long teacherId;
    @NotBlank @Column(nullable=false, unique=true)
    private String teacherCode;
    @NotBlank @Column(nullable=false)
    private String name;
    @Email @Column(unique=true)
    private String email;
    private String phone;
    private String designation;
    @ManyToOne(fetch=FetchType.LAZY) @JoinColumn(name="department_id")
    private Department department;
    private Boolean status = true;
}
