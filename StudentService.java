package com.m2m.service;



import com.m2m.dto.StudentDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface StudentService {
    StudentDTO createStudent(StudentDTO dto);
    Page<StudentDTO> getStudents(Pageable pageable);
    StudentDTO getStudent(Long id);
    StudentDTO enroll(Long studentId, Long courseId);
}

