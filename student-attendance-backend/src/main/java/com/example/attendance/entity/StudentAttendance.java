package com.example.attendance.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity @Table(name="student_attendance",
       uniqueConstraints=@UniqueConstraint(columnNames={"session_id","student_id"}))
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class StudentAttendance {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long attendanceId;
    @ManyToOne(fetch=FetchType.LAZY) @JoinColumn(name="session_id", nullable=false)
    private AttendanceSession session;
    @ManyToOne(fetch=FetchType.LAZY) @JoinColumn(name="student_id", nullable=false)
    private Student student;
    @ManyToOne(fetch=FetchType.LAZY) @JoinColumn(name="attendance_status_id", nullable=false)
    private AttendanceStatus attendanceStatus;
    private LocalDateTime markedAt;
    private String remarks;
}
