package com.institute.training_backend.controller;

import com.institute.training_backend.entity.Enrolment;
import com.institute.training_backend.service.EnrolmentService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/enrolments")
@CrossOrigin(origins = "http://localhost:4200")
public class EnrolmentController {
    private final EnrolmentService enrolmentService;

    public EnrolmentController(EnrolmentService enrolmentService) {
        this.enrolmentService = enrolmentService;
    }

    @GetMapping
    public List<Enrolment> getAll(@RequestParam(required = false) Long batchId) {
        if (batchId != null) {
            return enrolmentService.getByBatch(batchId);
        }
        return enrolmentService.getAll();
    }

    @GetMapping("/{id}")
    public Enrolment getById(@PathVariable Long id) { return enrolmentService.getById(id); }

    @PostMapping
    public ResponseEntity<Enrolment> create(@Valid @RequestBody Enrolment enrolment) {
        return ResponseEntity.status(HttpStatus.CREATED).body(enrolmentService.create(enrolment));
    }

    @PutMapping("/{id}")
    public Enrolment update(@PathVariable Long id, @Valid @RequestBody Enrolment enrolment) {
        return enrolmentService.update(id, enrolment);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        enrolmentService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
