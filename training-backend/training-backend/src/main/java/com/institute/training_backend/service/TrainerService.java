package com.institute.training_backend.service;

import com.institute.training_backend.entity.Trainer;
import com.institute.training_backend.repository.BatchRepository;
import com.institute.training_backend.repository.TrainerRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class TrainerService {
    private final TrainerRepository trainerRepository;
    private final BatchRepository batchRepository;

    public TrainerService(TrainerRepository trainerRepository, BatchRepository batchRepository) {
        this.trainerRepository = trainerRepository;
        this.batchRepository = batchRepository;
    }

    public List<Trainer> getAll() {
        return trainerRepository.findAll();
    }

    public Trainer getById(Long id) {
        return trainerRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Trainer not found with id: " + id));
    }

    public Trainer create(Trainer trainer) {
        return trainerRepository.save(trainer);
    }

    public Trainer update(Long id, Trainer updated) {
        Trainer existing = getById(id);
        existing.setTrainerCode(updated.getTrainerCode());
        existing.setFullName(updated.getFullName());
        existing.setEmail(updated.getEmail());
        existing.setPhone(updated.getPhone());
        existing.setExpertise(updated.getExpertise());
        existing.setActive(updated.getActive());
        return trainerRepository.save(existing);
    }

    public void delete(Long id) {
        Trainer existing = getById(id);
        if (batchRepository.existsByTrainerTrainerId(id)) {
            throw new IllegalStateException("Cannot delete trainer assigned to existing batches. Deactivate them instead.");
        }
        trainerRepository.delete(existing);
    }
}