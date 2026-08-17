package com.example.attendance.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@Entity @Table(name="student_enrollments",
       uniqueConstraints=@UniqueConstraint(columnNames={"student_id","class_id","academic_year"}))

public class StudentEnrollment {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long enrollmentId;
    @ManyToOne(fetch=FetchType.EAGER) @JoinColumn(name="student_id", nullable=false)
    private Student student;
    @ManyToOne(fetch=FetchType.EAGER) @JoinColumn(name="class_id", nullable=false)
    private ClassSection classSection;
    private String academicYear;
    private Integer semester;
    private LocalDate enrollmentDate;
    private Boolean status = true;
	public Long getEnrollmentId() {
		return enrollmentId;
	}
	public void setEnrollmentId(Long enrollmentId) {
		this.enrollmentId = enrollmentId;
	}
	public Student getStudent() {
		return student;
	}
	public void setStudent(Student student) {
		this.student = student;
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
	public LocalDate getEnrollmentDate() {
		return enrollmentDate;
	}
	public void setEnrollmentDate(LocalDate enrollmentDate) {
		this.enrollmentDate = enrollmentDate;
	}
	public Boolean getStatus() {
		return status;
	}
	public void setStatus(Boolean status) {
		this.status = status;
	}
    
    
}
