package com.institute.training_backend.controller;

import com.institute.training_backend.entity.Trainer;
import com.institute.training_backend.service.TrainerService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/trainers")
@CrossOrigin(origins = "http://localhost:4200")
public class TrainerController {
    private final TrainerService trainerService;

    public TrainerController(TrainerService trainerService) {
        this.trainerService = trainerService;
    }

    @GetMapping
    public List<Trainer> getAll() { return trainerService.getAll(); }

    @GetMapping("/{id}")
    public Trainer getById(@PathVariable Long id) { return trainerService.getById(id); }

    @PostMapping
    public ResponseEntity<Trainer> create(@Valid @RequestBody Trainer trainer) {
        return ResponseEntity.status(HttpStatus.CREATED).body(trainerService.create(trainer));
    }

    @PutMapping("/{id}")
    public Trainer update(@PathVariable Long id, @Valid @RequestBody Trainer trainer) {
        return trainerService.update(id, trainer);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        trainerService.delete(id);
        return ResponseEntity.noContent().build();
    }
}