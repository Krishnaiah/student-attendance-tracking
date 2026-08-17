package com.example.attendance.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Entity @Table(name="attendance_statuses")
public class AttendanceStatus {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long attendanceStatusId;
    @NotBlank @Column(nullable=false, unique=true)
    private String statusCode;
    @NotBlank @Column(nullable=false, unique=true)
    private String statusName;
    private String description;
	public Long getAttendanceStatusId() {
		return attendanceStatusId;
	}
	public void setAttendanceStatusId(Long attendanceStatusId) {
		this.attendanceStatusId = attendanceStatusId;
	}
	public String getStatusCode() {
		return statusCode;
	}
	public void setStatusCode(String statusCode) {
		this.statusCode = statusCode;
	}
	public String getStatusName() {
		return statusName;
	}
	public void setStatusName(String statusName) {
		this.statusName = statusName;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
    
    
    
}
