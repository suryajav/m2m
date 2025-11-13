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

import com.m2m.dto.CourseDTO;
import com.m2m.service.CourseService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/courses")


public class CourseController {
	
	
	
	private final CourseService courseService;


	public CourseController(CourseService courseService) {
	this.courseService = courseService;
	}


	@PostMapping("/surya")
	public ResponseEntity<CourseDTO> create(@Valid @RequestBody CourseDTO dto) {
	CourseDTO created = courseService.createCourse(dto);
	return ResponseEntity.ok(created);
	}


	@GetMapping("/{id}")
	public ResponseEntity<CourseDTO> getById(@PathVariable Long id) {
	return ResponseEntity.ok(courseService.getCourse(id));
	}

	@GetMapping
    public ResponseEntity<Page<CourseDTO>> list(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        Page<CourseDTO> result = courseService.getCourses(PageRequest.of(page, size));
        return ResponseEntity.ok(result);

	}

}
