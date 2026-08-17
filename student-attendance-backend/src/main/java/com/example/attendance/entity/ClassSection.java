package com.example.attendance.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Entity @Table(name="class_sections")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class ClassSection {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long classId;
    @NotBlank @Column(nullable=false)
    private String className;
    @NotBlank @Column(nullable=false)
    private String section;
    private String academicYear;
    private Integer semester;
    @ManyToOne(fetch=FetchType.LAZY) @JoinColumn(name="department_id")
    private Department department;
    @ManyToOne(fetch=FetchType.LAZY) @JoinColumn(name="class_teacher_id")
    private Teacher classTeacher;
    private Boolean status = true;
}
