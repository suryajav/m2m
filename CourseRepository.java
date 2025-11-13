package com.m2m.repository;

import java.awt.print.Pageable;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.m2m.entity.Course;

public interface CourseRepository       extends JpaRepository<Course,Long>{
	
	
	 Optional<Course> findByTitle(String title);

	

}
