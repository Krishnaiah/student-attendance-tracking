package com.example.attendance.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity @Table(name="subject_allocations")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class SubjectAllocation {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long allocationId;
    @ManyToOne(fetch=FetchType.LAZY) @JoinColumn(name="subject_id", nullable=false)
    private Subject subject;
    @ManyToOne(fetch=FetchType.LAZY) @JoinColumn(name="teacher_id", nullable=false)
    private Teacher teacher;
    @ManyToOne(fetch=FetchType.LAZY) @JoinColumn(name="class_id", nullable=false)
    private ClassSection classSection;
    private String academicYear;
    private Integer semester;
    private Boolean status = true;
}
