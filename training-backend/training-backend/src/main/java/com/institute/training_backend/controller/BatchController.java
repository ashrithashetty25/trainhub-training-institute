package com.institute.training_backend.controller;
import com.institute.training_backend.entity.Batch;
import com.institute.training_backend.service.BatchService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/batches")
@CrossOrigin(origins = "http://localhost:4200")
public class BatchController {
    private final BatchService batchService;

    public BatchController(BatchService batchService) {
        this.batchService = batchService;
    }

    @GetMapping
    public List<Batch> getAll() { return batchService.getAll(); }

    @GetMapping("/{id}")
    public Batch getById(@PathVariable Long id) { return batchService.getById(id); }

    @PostMapping
    public ResponseEntity<Batch> create(@Valid @RequestBody Batch batch) {
        return ResponseEntity.status(HttpStatus.CREATED).body(batchService.create(batch));
    }

    @PutMapping("/{id}")
    public Batch update(@PathVariable Long id, @Valid @RequestBody Batch batch) {
        return batchService.update(id, batch);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        batchService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
