package com.ivscheduler.controller;


import com.ivscheduler.customeexception.NotFoundException;
import com.ivscheduler.entity.CandidateEntity;
import com.ivscheduler.model.Candidate;
import com.ivscheduler.service.CandidateService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/candidates")
public class CandidateRestController {

    private final CandidateService candidateService;

    @Autowired
    public CandidateRestController(CandidateService candidateService) {
        this.candidateService = candidateService;
    }

    // --- GET All ---
    @GetMapping
    public List<CandidateEntity> getAllCandidates() {
        return candidateService.getAllCandidates();
    }

    // --- GET by ID ---
    @GetMapping("/{id}")
    public ResponseEntity<CandidateEntity> getCandidateById(@PathVariable Long id) {
        return candidateService.getCandidateById(id)
                .map(ResponseEntity::ok)
                .orElseThrow(() -> new NotFoundException(String.format("No candidate found with ID %s", id)));
    }

    // --- CREATE ---
    @PostMapping
    public ResponseEntity<CandidateEntity> createCandidate(@Valid @RequestBody Candidate candidate) {
        return new ResponseEntity<>(candidateService.createCandidate(candidate), HttpStatus.CREATED);
    }

    // --- UPDATE ---
    @PutMapping("/{id}")
    public ResponseEntity<CandidateEntity> updateCandidate(@PathVariable Long id, @Valid @RequestBody Candidate candidateDetails) {

        // Ensure the ID in the body matches the path variable ID for the update target
        candidateDetails.setId(id);
        CandidateEntity updatedCandidate = candidateService.updateCandidate(candidateDetails);
        return ResponseEntity.ok(updatedCandidate);
    }

    // --- DELETE ---
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCandidate(@PathVariable Long id) {
        candidateService.deleteCandidate(id);
        /*if (isDeleted) {
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }*/
        return ResponseEntity.noContent().build();
    }
}
