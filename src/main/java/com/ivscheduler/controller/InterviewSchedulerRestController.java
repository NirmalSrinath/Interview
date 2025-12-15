package com.ivscheduler.controller;

import com.ivscheduler.customeexception.NotFoundException;
import com.ivscheduler.entity.InterviewerDetails;
import com.ivscheduler.model.*;
import com.ivscheduler.model.enums.InterviewStatus;
import com.ivscheduler.service.InterviewSchedulerServices;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 *
 */
@RestController
@RequestMapping("/api/interview/scheduler")
class InterviewSchedulerRestController {

    private final InterviewSchedulerServices interviewerDetailService;

    public InterviewSchedulerRestController(InterviewSchedulerServices interviewerDetailService) {
        this.interviewerDetailService = interviewerDetailService;
    }

    // Scheduling an interview
    @PostMapping
    public ResponseEntity<ScheduleInterviewResponse> schedule(@RequestBody @Valid ScheduleInterviewRequest scheduleInterviewRequest) throws NotFoundException {
        return ResponseEntity.status(HttpStatus.CREATED).body(interviewerDetailService.scheduleInterview(scheduleInterviewRequest));
    }

    // Submitting feedback
    /*@PostMapping("/{interviewId}/feedback")
    public ResponseEntity<FeedbackResponse> submitFeedback(
            @PathVariable Long interviewId,
            @RequestBody SubmitFeedbackRequest request) throws NotFoundException {
        FeedbackResponse response = interviewerDetailService.submitFeedback(interviewId, request);
        return ResponseEntity.ok(response);
    }*/

    // Search with pagination and dynamic filtering
    @GetMapping
    public ResponseEntity<Page<InterviewSummary>> search(
            @RequestParam(required = false) String interviewerName,
            @RequestParam(required = false) String candidateName,
            @RequestParam(required = false) InterviewStatus status,
            Pageable pageable) {
        //Page<InterviewSummary> page = interviewService.searchInterviews(interviewerName, candidateName, status, pageable);
        //return ResponseEntity.ok(page);
        return ResponseEntity.ok(null);
    }
}