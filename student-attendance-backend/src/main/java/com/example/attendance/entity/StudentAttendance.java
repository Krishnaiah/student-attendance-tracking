package com.example.attendance.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity @Table(name="student_attendance",
       uniqueConstraints=@UniqueConstraint(columnNames={"session_id","student_id"}))

public class StudentAttendance {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long attendanceId;
    @ManyToOne(fetch=FetchType.EAGER) @JoinColumn(name="session_id", nullable=false)
    private AttendanceSession session;
    @ManyToOne(fetch=FetchType.EAGER) @JoinColumn(name="student_id", nullable=false)
    private Student student;
    @ManyToOne(fetch=FetchType.EAGER) @JoinColumn(name="attendance_status_id", nullable=false)
    private AttendanceStatus attendanceStatus;
    private LocalDateTime markedAt;
    private String remarks;
	public Long getAttendanceId() {
		return attendanceId;
	}
	public void setAttendanceId(Long attendanceId) {
		this.attendanceId = attendanceId;
	}
	public AttendanceSession getSession() {
		return session;
	}
	public void setSession(AttendanceSession session) {
		this.session = session;
	}
	public Student getStudent() {
		return student;
	}
	public void setStudent(Student student) {
		this.student = student;
	}
	public AttendanceStatus getAttendanceStatus() {
		return attendanceStatus;
	}
	public void setAttendanceStatus(AttendanceStatus attendanceStatus) {
		this.attendanceStatus = attendanceStatus;
	}
	public LocalDateTime getMarkedAt() {
		return markedAt;
	}
	public void setMarkedAt(LocalDateTime markedAt) {
		this.markedAt = markedAt;
	}
	public String getRemarks() {
		return remarks;
	}
	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}
    
    
}
