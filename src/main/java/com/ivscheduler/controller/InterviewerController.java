package com.ivscheduler.controller;

import com.ivscheduler.entity.CandidateEntity;
import com.ivscheduler.entity.InterviewerDetails;
import com.ivscheduler.model.Candidate;
import com.ivscheduler.service.InterviewerDetailService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/interviewer")
public class InterviewerController {

    private final InterviewerDetailService interviewerService;

    public InterviewerController(InterviewerDetailService interviewerService) {
        this.interviewerService = interviewerService;
    }

    @GetMapping
    public List<InterviewerDetails> getAllInterviewers() {
        return interviewerService.getAllInterviewers();
    }

    @GetMapping("/{id}")
    public InterviewerDetails getInterviewerById(@PathVariable Long id) {
        return interviewerService.getInterviewerById(id);
    }

    @PostMapping
    public InterviewerDetails createInterviewer(@RequestBody InterviewerDetails interviewer) {
        return interviewerService.saveInterviewer(interviewer);
    }
    @PutMapping("/{id}")
    public ResponseEntity<InterviewerDetails> updateCandidate(@PathVariable Long id, @Valid @RequestBody InterviewerDetails interviewerDetails) {
        InterviewerDetails updatedCandidate = interviewerService.updateCandidate(interviewerDetails, id);
        return ResponseEntity.ok(updatedCandidate);
    }


    @DeleteMapping("/{id}")
    public void deleteInterviewer(@PathVariable Long id) {
        interviewerService.deleteInterviewer(id);
    }
}