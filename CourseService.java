package com.m2m.service;




import com.m2m.dto.CourseDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

public interface CourseService {
    CourseDTO createCourse(CourseDTO dto);
    CourseDTO getCourse(Long id);
    Page<CourseDTO> getCourses(Pageable pageable);
}

