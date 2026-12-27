package com.institute.training_backend.service;

import com.institute.training_backend.entity.Batch;
import com.institute.training_backend.entity.Course;
import com.institute.training_backend.entity.Trainer;
import com.institute.training_backend.repository.BatchRepository;
import com.institute.training_backend.repository.CourseRepository;
import com.institute.training_backend.repository.EnrolmentRepository;
import com.institute.training_backend.repository.TrainerRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class BatchService {
    private final BatchRepository batchRepository;
    private final CourseRepository courseRepository;
    private final TrainerRepository trainerRepository;
    private final EnrolmentRepository enrolmentRepository;

    public BatchService(BatchRepository batchRepository, CourseRepository courseRepository,
                        TrainerRepository trainerRepository, EnrolmentRepository enrolmentRepository) {
        this.batchRepository = batchRepository;
        this.courseRepository = courseRepository;
        this.trainerRepository = trainerRepository;
        this.enrolmentRepository = enrolmentRepository;
    }

    public List<Batch> getAll() {
        return batchRepository.findAll();
    }

    public Batch getById(Long id) {
        return batchRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Batch not found with id: " + id));
    }

    public Batch create(Batch batch) {
        validateDates(batch);
        Course course = courseRepository.findById(batch.getCourse().getCourseId())
                .orElseThrow(() -> new IllegalArgumentException("Course not found"));
        Trainer trainer = trainerRepository.findById(batch.getTrainer().getTrainerId())
                .orElseThrow(() -> new IllegalArgumentException("Trainer not found"));
        batch.setCourse(course);
        batch.setTrainer(trainer);
        return batchRepository.save(batch);
    }

    public Batch update(Long id, Batch updated) {
        validateDates(updated);
        Batch existing = getById(id);
        Course course = courseRepository.findById(updated.getCourse().getCourseId())
                .orElseThrow(() -> new IllegalArgumentException("Course not found"));
        Trainer trainer = trainerRepository.findById(updated.getTrainer().getTrainerId())
                .orElseThrow(() -> new IllegalArgumentException("Trainer not found"));

        existing.setBatchCode(updated.getBatchCode());
        existing.setCourse(course);
        existing.setTrainer(trainer);
        existing.setStartDate(updated.getStartDate());
        existing.setEndDate(updated.getEndDate());
        existing.setMode(updated.getMode());
        existing.setCapacity(updated.getCapacity());
        existing.setStatus(updated.getStatus());
        return batchRepository.save(existing);
    }

    public void delete(Long id) {
        Batch existing = getById(id);
        if (enrolmentRepository.existsByBatchBatchId(id)) {
            throw new IllegalStateException("Cannot delete batch with existing enrolments. Set status to Cancelled instead.");
        }
        batchRepository.delete(existing);
    }

    private void validateDates(Batch batch) {
        if (batch.getEndDate().isBefore(batch.getStartDate())) {
            throw new IllegalArgumentException("End date cannot be earlier than start date.");
        }
    }
}