package com.m2m.service;



import com.m2m.dto.CourseDTO;
import com.m2m.entity.Course;
import com.m2m.repository.CourseRepository;
import com.m2m.service.CourseService;
import org.modelmapper.ModelMapper;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class CourseServiceImpl implements CourseService {

    private final CourseRepository courseRepo;
    private final ModelMapper mapper;

    // constructor injection (preferred)
    public CourseServiceImpl(CourseRepository courseRepo, ModelMapper mapper) {
        this.courseRepo = courseRepo;
        this.mapper = mapper;
    }

    @Override
    public CourseDTO createCourse(CourseDTO dto) {
        // optional friendly check - DB unique constraint is the final guard
        courseRepo.findByTitle(dto.getTitle())
                .ifPresent(c -> { throw new DataIntegrityViolationException("Course title already exists"); });

        Course course = mapper.map(dto, Course.class);
        Course saved = courseRepo.save(course);
        return mapper.map(saved, CourseDTO.class);
    }

    @Override
    public CourseDTO getCourse(Long id) {
        Course course = courseRepo.findById(id).orElseThrow(() -> new RuntimeException("Course not found"));
        return mapper.map(course, CourseDTO.class);
    }

    @Override
    public Page<CourseDTO> getCourses(Pageable pageable) {
        return courseRepo.findAll(pageable)
                .map(course -> mapper.map(course, CourseDTO.class));
    }
    }

