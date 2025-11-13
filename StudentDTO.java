package com.m2m.dto;

import java.util.HashSet;
import java.util.Set;

import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class StudentDTO {
	
	
	private Long id ;
	
	@NotBlank(message = "Name is requried")
	private String name;
	
	@NotBlank(message = "Email is requried")
    @Email(message =" invalid email")
	private String email;
	
	@NotBlank(message = "Number is requried")
	private String phone;
	  
	private Set<CourseDTO> courses =new HashSet<>();
	
	
	 public StudentDTO(Long id, @NotBlank(message = "Name is requried") String name,
			@NotBlank(message = "Email is requried") @Email(message = " invalid email") String email,
			@NotBlank(message = "Number is requried") String phone, Set<CourseDTO> courses) {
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


	public Set<CourseDTO> getCourses() {
		return courses;
	}


	public void setCourses(Set<CourseDTO> courses) {
		this.courses = courses;
	}


	public StudentDTO() {
		super();
		// TODO Auto-generated constructor stub
	}


	// custom bean validation: email and phone must not be identical strings
    @AssertTrue(message = "Email and phone must not be the same")
    public boolean isEmailNotPhone() {
        if (email == null || phone == null) return true;
        return !email.trim().equalsIgnoreCase(phone.trim());
    }

}
