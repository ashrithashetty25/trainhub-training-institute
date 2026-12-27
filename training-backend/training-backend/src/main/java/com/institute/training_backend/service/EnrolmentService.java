package com.institute.training_backend.service;

import com.institute.training_backend.entity.Batch;
import com.institute.training_backend.entity.Enrolment;
import com.institute.training_backend.entity.Student;
import com.institute.training_backend.repository.BatchRepository;
import com.institute.training_backend.repository.EnrolmentRepository;
import com.institute.training_backend.repository.StudentRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class EnrolmentService {
    private final EnrolmentRepository enrolmentRepository;
    private final StudentRepository studentRepository;
    private final BatchRepository batchRepository;

    public EnrolmentService(EnrolmentRepository enrolmentRepository, StudentRepository studentRepository,
                            BatchRepository batchRepository) {
        this.enrolmentRepository = enrolmentRepository;
        this.studentRepository = studentRepository;
        this.batchRepository = batchRepository;
    }

    public List<Enrolment> getAll() {
        return enrolmentRepository.findAll();
    }

    public List<Enrolment> getByBatch(Long batchId) {
        return enrolmentRepository.findByBatchBatchId(batchId);
    }

    public Enrolment getById(Long id) {
        return enrolmentRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Enrolment not found with id: " + id));
    }

    public Enrolment create(Enrolment enrolment) {
        Long studentId = enrolment.getStudent().getStudentId();
        Long batchId = enrolment.getBatch().getBatchId();

        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new IllegalArgumentException("Student not found with id: " + studentId));
        Batch batch = batchRepository.findById(batchId)
                .orElseThrow(() -> new IllegalArgumentException("Batch not found with id: " + batchId));

        if ("Enrolled".equalsIgnoreCase(enrolment.getStatus())) {
            // Rule 1: Prevent duplicate active enrolment
            if (enrolmentRepository.existsByStudentStudentIdAndBatchBatchIdAndStatus(studentId, batchId, "Enrolled")) {
                throw new IllegalStateException("Student is already actively enrolled in this batch.");
            }
            // Rule 2: Validate batch capacity
            long activeCount = enrolmentRepository.countByBatchBatchIdAndStatus(batchId, "Enrolled");
            if (activeCount >= batch.getCapacity()) {
                throw new IllegalStateException("Batch is full (" + activeCount + "/" + batch.getCapacity() + "). Cannot enrol student.");
            }
        }

        enrolment.setStudent(student);
        enrolment.setBatch(batch);
        return enrolmentRepository.save(enrolment);
    }

    public Enrolment update(Long id, Enrolment updated) {
        Enrolment existing = getById(id);
        existing.setEnrolmentDate(updated.getEnrolmentDate());
        existing.setStatus(updated.getStatus());
        existing.setAttendancePercentage(updated.getAttendancePercentage());
        existing.setRemarks(updated.getRemarks());
        return enrolmentRepository.save(existing);
    }

    public void delete(Long id) {
        Enrolment existing = getById(id);
        enrolmentRepository.delete(existing);
    }
}