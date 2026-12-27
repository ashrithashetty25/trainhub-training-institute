package com.institute.training_backend.service;

import com.institute.training_backend.entity.Course;
import com.institute.training_backend.repository.BatchRepository;
import com.institute.training_backend.repository.CourseRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CourseService {
    private final CourseRepository courseRepository;
    private final BatchRepository batchRepository;

    public CourseService(CourseRepository courseRepository, BatchRepository batchRepository) {
        this.courseRepository = courseRepository;
        this.batchRepository = batchRepository;
    }

    public List<Course> getAll() {
        return courseRepository.findAll();
    }

    public Course getById(Long id) {
        return courseRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Course not found with id: " + id));
    }

    public Course create(Course course) {
        return courseRepository.save(course);
    }

    public Course update(Long id, Course updated) {
        Course existing = getById(id);
        existing.setCourseCode(updated.getCourseCode());
        existing.setTitle(updated.getTitle());
        existing.setCategory(updated.getCategory());
        existing.setDurationHours(updated.getDurationHours());
        existing.setFee(updated.getFee());
        existing.setDescription(updated.getDescription());
        existing.setActive(updated.getActive());
        return courseRepository.save(existing);
    }

    public void delete(Long id) {
        Course existing = getById(id);
        if (batchRepository.existsByCourseCourseId(id)) {
            throw new IllegalStateException("Cannot delete course with existing batches. Deactivate it instead.");
        }
        courseRepository.delete(existing);
    }
}