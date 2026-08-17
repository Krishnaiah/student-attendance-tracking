package com.example.attendance.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@Entity @Table(name="student_enrollments",
       uniqueConstraints=@UniqueConstraint(columnNames={"student_id","class_id","academic_year"}))
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class StudentEnrollment {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long enrollmentId;
    @ManyToOne(fetch=FetchType.LAZY) @JoinColumn(name="student_id", nullable=false)
    private Student student;
    @ManyToOne(fetch=FetchType.LAZY) @JoinColumn(name="class_id", nullable=false)
    private ClassSection classSection;
    private String academicYear;
    private Integer semester;
    private LocalDate enrollmentDate;
    private Boolean status = true;
}
