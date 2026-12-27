package com.institute.training_backend.repository;

import com.institute.training_backend.entity.Enrolment;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface EnrolmentRepository extends JpaRepository<Enrolment, Long> {
    boolean existsByBatchBatchId(Long batchId);
    boolean existsByStudentStudentId(Long studentId);
    boolean existsByStudentStudentIdAndBatchBatchIdAndStatus(Long studentId, Long batchId, String status);
    long countByBatchBatchIdAndStatus(Long batchId, String status);
    List<Enrolment> findByBatchBatchId(Long batchId);
}