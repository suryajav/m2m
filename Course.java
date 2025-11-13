package com.m2m.entity;

import java.util.HashSet;
import java.util.Set;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;

@Entity
@Table(name = "courses" , uniqueConstraints = {@UniqueConstraint (columnNames = "title") })

public class Course {
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	
	private Long id;
	
	public Course() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Course(Long id, String title, String description, Set<Student> students) {
		super();
		this.id = id;
		this.title = title;
		this.description = description;
		this.students = students;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public Set<Student> getStudents() {
		return students;
	}

	public void setStudents(Set<Student> students) {
		this.students = students;
	}

	@Column(nullable=false)
	private String title;
	
	 private String description;
	 
	 @ManyToMany(mappedBy="courses")
	 private Set<Student> students = new HashSet<>();

}
