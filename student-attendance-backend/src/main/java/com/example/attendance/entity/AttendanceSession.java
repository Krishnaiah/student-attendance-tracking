package com.example.attendance.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.*;

@Entity @Table(name="attendance_sessions")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class AttendanceSession {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long sessionId;
    @ManyToOne(fetch=FetchType.LAZY) @JoinColumn(name="class_id", nullable=false)
    private ClassSection classSection;
    @ManyToOne(fetch=FetchType.LAZY) @JoinColumn(name="subject_id", nullable=false)
    private Subject subject;
    @ManyToOne(fetch=FetchType.LAZY) @JoinColumn(name="teacher_id", nullable=false)
    private Teacher teacher;
    private LocalDate attendanceDate;
    private LocalTime startTime;
    private LocalTime endTime;
    private String sessionType;
    private String status;
}
