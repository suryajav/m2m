package com.m2m.service;

import com.m2m.dto.CourseDTO;
import com.m2m.dto.StudentDTO;
import com.m2m.entity.Course;
import com.m2m.entity.Student;
import com.m2m.repository.CourseRepository;
import com.m2m.repository.StudentRepository;
import com.m2m.service.StudentService;
import org.modelmapper.ModelMapper;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.stream.Collectors;

@Service
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepo;
    private final CourseRepository courseRepo;
    private final ModelMapper mapper;

    public StudentServiceImpl(StudentRepository studentRepo,
                              CourseRepository courseRepo,
                              ModelMapper mapper) {
        this.studentRepo = studentRepo;
        this.courseRepo = courseRepo;
        this.mapper = mapper;
    }

    @Override
    public StudentDTO createStudent(StudentDTO dto) {
        // friendly pre-checks (DB unique constraints still guard final)
        studentRepo.findByEmail(dto.getEmail())
                .ifPresent(s -> { throw new DataIntegrityViolationException("Email already used"); });
        studentRepo.findByPhone(dto.getPhone())
                .ifPresent(s -> { throw new DataIntegrityViolationException("Phone already used"); });

        Student student = mapper.map(dto, Student.class);
        // if you want to initialize created date, etc. add here
        Student saved = studentRepo.save(student);

        StudentDTO out = mapper.map(saved, StudentDTO.class);
        // avoid including full course details for initial create response
        out.setCourses(null);
        return out;
    }

    @Override
    public Page<StudentDTO> getStudents(Pageable pageable) {
        // return paged list mapped to DTOs (without heavy nested courses)
        return studentRepo.findAll(pageable)
                .map(s -> {
                    StudentDTO dto = mapper.map(s, StudentDTO.class);
                    dto.setCourses(null); // keep list view light
                    return dto;
                });
    }

    @Override
    public StudentDTO getStudent(Long id) {
        Student s = studentRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found"));
        StudentDTO dto = mapper.map(s, StudentDTO.class);
        // include mapped CourseDTO set for detail endpoint
        dto.setCourses(s.getCourses().stream()
                .map(c -> mapper.map(c, CourseDTO.class))
                .collect(Collectors.toSet()));
        return dto;
    }

    @Override
    @Transactional
    public StudentDTO enroll(Long studentId, Long courseId) {
        Student s = studentRepo.findById(studentId)
                .orElseThrow(() -> new RuntimeException("Student not found"));
        Course c = courseRepo.findById(courseId)
                .orElseThrow(() -> new RuntimeException("Course not found"));

        // add course to student (owning side)
        s.getCourses().add(c);
        // persist relationship
        Student saved = studentRepo.save(s);

        StudentDTO dto = mapper.map(saved, StudentDTO.class);
        // include mapped courses in response
        dto.setCourses(saved.getCourses().stream()
                .map(x -> mapper.map(x, CourseDTO.class))
                .collect(Collectors.toSet()));
        return dto;
    }
}

	
	


