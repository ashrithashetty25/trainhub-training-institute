package com.institute.training_backend.repository;

import com.institute.training_backend.entity.Batch;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BatchRepository extends JpaRepository<Batch, Long> {
    boolean existsByCourseCourseId(Long courseId);
    boolean existsByTrainerTrainerId(Long trainerId);
}