package com.basketballmanager.training.controller;

import com.basketballmanager.training.dto.TrainingClassRequest;
import com.basketballmanager.training.dto.TrainingClassResponse;
import com.basketballmanager.training.service.TrainingClassService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * Training class management REST API.
 */
@RestController
@RequestMapping("/api/classes")
public class TrainingClassController {
    private final TrainingClassService trainingClassService;

    public TrainingClassController(TrainingClassService trainingClassService) {
        this.trainingClassService = trainingClassService;
    }

    @GetMapping
    public ResponseEntity<Page<TrainingClassResponse>> search(@RequestParam(required = false) String search,
                                                              Pageable pageable) {
        return ResponseEntity.ok(trainingClassService.search(search, pageable));
    }

    @PostMapping
    public ResponseEntity<TrainingClassResponse> create(@Valid @RequestBody TrainingClassRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(trainingClassService.create(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<TrainingClassResponse> update(@PathVariable Long id,
                                                        @Valid @RequestBody TrainingClassRequest request) {
        return ResponseEntity.ok(trainingClassService.update(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        trainingClassService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
