package com.example.attendance.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

@Entity @Table(name="teachers")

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
    @ManyToOne(fetch=FetchType.EAGER) @JoinColumn(name="department_id")
    private Department department;
    private Boolean status = true;
	public Long getTeacherId() {
		return teacherId;
	}
	public void setTeacherId(Long teacherId) {
		this.teacherId = teacherId;
	}
	public String getTeacherCode() {
		return teacherCode;
	}
	public void setTeacherCode(String teacherCode) {
		this.teacherCode = teacherCode;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getPhone() {
		return phone;
	}
	public void setPhone(String phone) {
		this.phone = phone;
	}
	public String getDesignation() {
		return designation;
	}
	public void setDesignation(String designation) {
		this.designation = designation;
	}
	public Department getDepartment() {
		return department;
	}
	public void setDepartment(Department department) {
		this.department = department;
	}
	public Boolean getStatus() {
		return status;
	}
	public void setStatus(Boolean status) {
		this.status = status;
	}
    
    
}
