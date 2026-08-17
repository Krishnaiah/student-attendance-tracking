package com.example.attendance.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Entity @Table(name="class_sections")

public class ClassSection {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long classId;
    @NotBlank @Column(nullable=false)
    private String className;
    @NotBlank @Column(nullable=false)
    private String section;
    private String academicYear;
    private Integer semester;
    @ManyToOne(fetch=FetchType.EAGER) @JoinColumn(name="department_id")
    private Department department;
    @ManyToOne(fetch=FetchType.EAGER) @JoinColumn(name="class_teacher_id")
    private Teacher classTeacher;
    private Boolean status = true;
	public Long getClassId() {
		return classId;
	}
	public void setClassId(Long classId) {
		this.classId = classId;
	}
	public String getClassName() {
		return className;
	}
	public void setClassName(String className) {
		this.className = className;
	}
	public String getSection() {
		return section;
	}
	public void setSection(String section) {
		this.section = section;
	}
	public String getAcademicYear() {
		return academicYear;
	}
	public void setAcademicYear(String academicYear) {
		this.academicYear = academicYear;
	}
	public Integer getSemester() {
		return semester;
	}
	public void setSemester(Integer semester) {
		this.semester = semester;
	}
	public Department getDepartment() {
		return department;
	}
	public void setDepartment(Department department) {
		this.department = department;
	}
	public Teacher getClassTeacher() {
		return classTeacher;
	}
	public void setClassTeacher(Teacher classTeacher) {
		this.classTeacher = classTeacher;
	}
	public Boolean getStatus() {
		return status;
	}
	public void setStatus(Boolean status) {
		this.status = status;
	}
    
    
    
}
