package com.example.attendance.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Entity @Table(name="subjects")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Subject {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long subjectId;
    @NotBlank @Column(nullable=false, unique=true)
    private String subjectCode;
    @NotBlank @Column(nullable=false)
    private String subjectName;
    @ManyToOne(fetch=FetchType.LAZY) @JoinColumn(name="department_id")
    private Department department;
    private Integer credits;
    private Integer semester;
    private Boolean status = true;
}
