package com.example.attendance.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.*;

@Entity @Table(name="attendance_sessions")

public class AttendanceSession {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long sessionId;
    @ManyToOne(fetch=FetchType.EAGER) @JoinColumn(name="class_id", nullable=false)
    private ClassSection classSection;
    @ManyToOne(fetch=FetchType.EAGER) @JoinColumn(name="subject_id", nullable=false)
    private Subject subject;
    @ManyToOne(fetch=FetchType.EAGER) @JoinColumn(name="teacher_id", nullable=false)
    private Teacher teacher;
    private LocalDate attendanceDate;
    private LocalTime startTime;
    private LocalTime endTime;
    private String sessionType;
    private String status;
	public Long getSessionId() {
		return sessionId;
	}
	public void setSessionId(Long sessionId) {
		this.sessionId = sessionId;
	}
	public ClassSection getClassSection() {
		return classSection;
	}
	public void setClassSection(ClassSection classSection) {
		this.classSection = classSection;
	}
	public Subject getSubject() {
		return subject;
	}
	public void setSubject(Subject subject) {
		this.subject = subject;
	}
	public Teacher getTeacher() {
		return teacher;
	}
	public void setTeacher(Teacher teacher) {
		this.teacher = teacher;
	}
	public LocalDate getAttendanceDate() {
		return attendanceDate;
	}
	public void setAttendanceDate(LocalDate attendanceDate) {
		this.attendanceDate = attendanceDate;
	}
	public LocalTime getStartTime() {
		return startTime;
	}
	public void setStartTime(LocalTime startTime) {
		this.startTime = startTime;
	}
	public LocalTime getEndTime() {
		return endTime;
	}
	public void setEndTime(LocalTime endTime) {
		this.endTime = endTime;
	}
	public String getSessionType() {
		return sessionType;
	}
	public void setSessionType(String sessionType) {
		this.sessionType = sessionType;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
    
    
    
}
