package com.m2m.entity;

import java.util.HashSet;
import java.util.Set;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;

@Entity
@Table(name="students",
uniqueConstraints = { @UniqueConstraint(columnNames = "email"),
		@UniqueConstraint(columnNames = "phone")
})

public class Student {
	
	
	
	 @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
	 
	 @Column(nullable=false)
	 private Long id;
	 
	 @Column(nullable=false)
	 
	 private String name;
	 
	 @Column(nullable=false)
	 
	 private String email;
	 
	 @Column(nullable=false)
	 
	 private String phone;
	 
	 
@ManyToMany
@JoinTable(name = "student_course" ,
joinColumns= @JoinColumn(name = "student_id"),
inverseJoinColumns = @JoinColumn(name="course_id")) 


private Set<Course> courses = new HashSet<>();


public Student() {
	super();
	// TODO Auto-generated constructor stub
}


public Student(Long id, String name, String email, String phone, Set<Course> courses) {
	super();
	this.id = id;
	this.name = name;
	this.email = email;
	this.phone = phone;
	this.courses = courses;
}


public Long getId() {
	return id;
}


public void setId(Long id) {
	this.id = id;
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


public Set<Course> getCourses() {
	return courses;
}


public void setCourses(Set<Course> courses) {
	this.courses = courses;
}
	 
	 
	 
}
