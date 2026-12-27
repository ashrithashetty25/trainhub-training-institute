package com.institute.training_backend.service;

import com.institute.training_backend.entity.Student;
import com.institute.training_backend.repository.EnrolmentRepository;
import com.institute.training_backend.repository.StudentRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class StudentService {
    private final StudentRepository studentRepository;
    private final EnrolmentRepository enrolmentRepository;

    public StudentService(StudentRepository studentRepository, EnrolmentRepository enrolmentRepository) {
        this.studentRepository = studentRepository;
        this.enrolmentRepository = enrolmentRepository;
    }

    public List<Student> getAll() {
        return studentRepository.findAll();
    }

    public Student getById(Long id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Student not found with id: " + id));
    }

    public Student create(Student student) {
        return studentRepository.save(student);
    }

    public Student update(Long id, Student updated) {
        Student existing = getById(id);
        existing.setStudentCode(updated.getStudentCode());
        existing.setFullName(updated.getFullName());
        existing.setEmail(updated.getEmail());
        existing.setPhone(updated.getPhone());
        existing.setQualification(updated.getQualification());
        existing.setRegistrationDate(updated.getRegistrationDate());
        existing.setStatus(updated.getStatus());
        return studentRepository.save(existing);
    }

    public void delete(Long id) {
        Student existing = getById(id);
        if (enrolmentRepository.existsByStudentStudentId(id)) {
            throw new IllegalStateException("Cannot delete student with existing enrolments. Set status to Inactive instead.");
        }
        studentRepository.delete(existing);
    }
}