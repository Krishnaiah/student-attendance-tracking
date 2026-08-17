package com.example.attendance.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity @Table(name="subject_allocations")

public class SubjectAllocation {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long allocationId;
    @ManyToOne(fetch=FetchType.EAGER) @JoinColumn(name="subject_id", nullable=false)
    private Subject subject;
    @ManyToOne(fetch=FetchType.EAGER) @JoinColumn(name="teacher_id", nullable=false)
    private Teacher teacher;
    @ManyToOne(fetch=FetchType.EAGER) @JoinColumn(name="class_id", nullable=false)
    private ClassSection classSection;
    private String academicYear;
    private Integer semester;
    private Boolean status = true;
	public Long getAllocationId() {
		return allocationId;
	}
	public void setAllocationId(Long allocationId) {
		this.allocationId = allocationId;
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
	public ClassSection getClassSection() {
		return classSection;
	}
	public void setClassSection(ClassSection classSection) {
		this.classSection = classSection;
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
	public Boolean getStatus() {
		return status;
	}
	public void setStatus(Boolean status) {
		this.status = status;
	}
    
    
}
