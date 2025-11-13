package com.m2m.controller;

import org.hibernate.query.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.m2m.dto.StudentDTO;
import com.m2m.service.StudentService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/student")


public class StudentController {
	
	 private final StudentService studentService;
	    public StudentController(StudentService studentService){ this.studentService = studentService; }

	    @PostMapping
	    public ResponseEntity<StudentDTO> create(@Valid @RequestBody StudentDTO dto){
	        StudentDTO created = studentService.createStudent(dto);
	        return ResponseEntity.ok(created);
	    }

	    @GetMapping
	    public ResponseEntity<Object> list(@RequestParam(defaultValue = "0") int page,
	                                                 @RequestParam(defaultValue = "10") int size){
	        return ResponseEntity.ok(studentService.getStudents(PageRequest.of(page, size)));
	    }

	    @GetMapping("/{id}")
	    public ResponseEntity<StudentDTO> get(@PathVariable Long id){
	        return ResponseEntity.ok(studentService.getStudent(id));
	    }

	    @PostMapping("/{studentId}/courses/{courseId}")
	    public ResponseEntity<StudentDTO> enroll(@PathVariable Long studentId, @PathVariable Long courseId){
	        return ResponseEntity.ok(studentService.enroll(studentId, courseId));
	    }
	}
	
	
	


