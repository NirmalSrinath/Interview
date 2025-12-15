package com.ivscheduler.service;

import com.ivscheduler.customeexception.DataAlreadyExistException;
import com.ivscheduler.customeexception.NotFoundException;
import com.ivscheduler.entity.*;
import com.ivscheduler.model.*;
import com.ivscheduler.model.enums.InterviewStatus;
import com.ivscheduler.repository.*;
import jakarta.validation.ValidationException;
import org.springframework.beans.BeanUtils;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@Transactional
public class InterviewSchedulerServices {

    private final CandidateRepository candidateRepo;
    private final InterviewerDetailsRepository interviewerRepo;
    private final InterviewRepository interviewRepo;
    private final FeedbackRepository feedbackRepo;
    private final NotificationService notificationService; // stubbed
    private final InterviewerDetailsRepository interviewerDetailsRepository; // stubbed
    private final ScheduleInterviewRepository scheduleInterviewRepository; // stubbed
    private final ScheduleInterviewsRepository scheduleInterviewsRepository; // stubbed

    public InterviewSchedulerServices(
            CandidateRepository candidateRepo, InterviewerDetailsRepository interviewerRepo,
            InterviewRepository interviewRepo, FeedbackRepository feedbackRepo,
            NotificationService notificationService, InterviewerDetailsRepository interviewerDetailsRepository,
            ScheduleInterviewRepository scheduleInterviewRepository, ScheduleInterviewsRepository scheduleInterviewsRepository) {
        this.candidateRepo = candidateRepo;
        this.interviewerRepo = interviewerRepo;
        this.interviewRepo = interviewRepo;
        this.feedbackRepo = feedbackRepo;
        this.notificationService = notificationService;
        this.interviewerDetailsRepository = interviewerDetailsRepository;
        this.scheduleInterviewRepository = scheduleInterviewRepository;
        this.scheduleInterviewsRepository = scheduleInterviewsRepository;
    }


    public ScheduleInterviewResponse scheduleInterview(ScheduleInterviewRequest req) throws NotFoundException {

        CandidateEntity candidate = candidateRepo.findById(req.getCandidateId())
                .orElseThrow(() -> new NotFoundException("Candidate not found", null));

        List<InterviewerDetails> interviewerDetails = findInterviewerDetails(req);

        //List<InterviewerDetails> interviewers = interviewerRepo.findAllById(req.getInterviewerIds());
        checkInterviewerIsAvailable(req);

       /* if (interviewerDetails.size() != req.getInterviewerIds().size()) {
            throw new ValidationException("One or more interviewers not found");
        }

        if (req.getScheduledAt() == null || req.getScheduledAt().isBefore(LocalDateTime.now())) {
            throw new ValidationException("scheduledAt must be in the future");
        }*/

        Interview interview = new Interview();
        interview.setCandidate(candidate);
        interview.setInterviewers(Set.copyOf(interviewerDetails));
        interview.setScheduledAt(req.getScheduledAt());
        interview.setDurationMinutes(req.getDuration());
        interview.setType(req.getType().name());
        interview.setLocation(req.getLocation());
        interview.setNotes(req.getNotes());
        interview.setStatus(InterviewStatus.SCHEDULED);
        interview.setStartTime(req.getScheduledAt());
        interview.setEndTime(req.getScheduledAt().plusMinutes(req.getDuration()));


        InterviewSchedule interviewSchedule = new InterviewSchedule();
        BeanUtils.copyProperties(req, interviewSchedule);
        interviewSchedule.setStatus(InterviewStatus.SCHEDULED);
        //InterviewSchedule interviewSchedule1 = scheduleInterviewRepository.save(interviewSchedule);

        InterviewSchedule interviewScheduleRes = scheduleInterviewRepository.save(interviewSchedule);

        createScheduleInterviews(req, interviewScheduleRes);

        // Interview saved = interviewRepo.save(interview);

        // notificationService.notifyScheduled(saved); // email/SMS/etc.

        return new ScheduleInterviewResponse(interviewScheduleRes.getInterviewId(),
                interviewScheduleRes.getStatus(), interviewScheduleRes.getScheduledAt());
    }

    private void createScheduleInterviews(ScheduleInterviewRequest req, InterviewSchedule interviewScheduleRes) {
        Set<ScheduleInterviews> scheduleInterviews = req.getInterviewerIds().stream().map(s -> {
            return ScheduleInterviews.builder()
                    .interviewerId(s)
                    .candidateId(req.getCandidateId())
                    .startDate(req.getScheduledAt())
                    .endDate(req.getScheduledAt().plusMinutes(req.getDuration()))
                    .status(InterviewStatus.SCHEDULED)
                    .scheduleInterviewsId(interviewScheduleRes.getInterviewId())
                    .build();
        }).collect(Collectors.toSet());
        scheduleInterviewsRepository.saveAll(scheduleInterviews);
    }

    private void checkInterviewerIsAvailable(ScheduleInterviewRequest req) {
        if(LocalDateTime.now().isAfter(req.getScheduledAt())){
            throw new RuntimeException("The scheduled date is later than the current date.");
        }
        checkCandidateIsExistLast30Days(req);

        Optional<List<ScheduleInterviews>> findByIdInAndStartDateBetween = scheduleInterviewsRepository
                .findByIdInAndStartDateBetween(req.getInterviewerIds(),
                        req.getScheduledAt().with(LocalTime.MIN),
                        req.getScheduledAt().with(LocalTime.MAX));

        findByIdInAndStartDateBetween
                .ifPresent(d -> {
                    if (!CollectionUtils.isEmpty(d)) {
                        checkInterviewerHaveScheduled(req, d);
                    }
                });
    }

    private void checkCandidateIsExistLast30Days(ScheduleInterviewRequest req) {
        Optional<InterviewSchedule> byIdInAndScheduledAtBetween = scheduleInterviewRepository
                .findByCandidateIdAndScheduledAtBetween(req.getCandidateId(),
                        req.getScheduledAt().minusDays(30),
                        req.getScheduledAt());

        if (!byIdInAndScheduledAtBetween.isEmpty()) {
            throw new DataAlreadyExistException("The Candidate already exist");
        }
    }

    private void checkInterviewerHaveScheduled(ScheduleInterviewRequest req, List<ScheduleInterviews> interviewScheduleList) {
        Optional<ScheduleInterviews> interviewSchedule = interviewScheduleList.stream()
                .filter(s -> isWithinRange(s, req)).findFirst();
        interviewSchedule.ifPresent(s -> {
            throw new DataAlreadyExistException(
                    String.format("Conflict: Interviewer ID %s already has a scheduled interview at this time between %s to %s.",
                            s.getInterviewerId(), s.getStartDate(), s.getEndDate()));
        });
    }

    private boolean isWithinRange(ScheduleInterviews currentScheduler, ScheduleInterviewRequest req) {
        LocalDateTime schedulerStartDate = req.getScheduledAt();
        LocalDateTime schedulerEnd = req.getScheduledAt().plusMinutes(req.getDuration());
        //LocalDateTime target = currentScheduler.getStartDate().plusMinutes(currentScheduler.getDuration());
        LocalDateTime target = currentScheduler.getEndDate();

        return (target.isAfter(schedulerStartDate) || target.isEqual(schedulerStartDate))
                && (target.isBefore(schedulerEnd) || target.isEqual(schedulerEnd));
    }

    private List<InterviewerDetails> findInterviewerDetails(ScheduleInterviewRequest req) {
        List<InterviewerDetails> interviewer = interviewerDetailsRepository.findByIdIn(req.getInterviewerIds())
                .orElseThrow(() -> new NotFoundException("One or more interviewers not found", null));
        if (interviewer.size() < req.getInterviewerIds().size()) {
            String listOfId = req.getInterviewerIds().stream()
                    .filter(interviewerId -> !interviewer.stream().map(f -> f.getId()).toList().contains(interviewerId))
                    .map(interviewerId -> String.valueOf(interviewerId))
                    .collect(Collectors.joining());

            throw new NotFoundException(String.format("Failed to retrieve interviewer record; ID %s does not exist.", listOfId));
        }
        return interviewer;
    }

    public FeedbackResponse submitFeedback(Long interviewId, SubmitFeedbackRequest req) throws NotFoundException {
        Interview interview = interviewRepo.findById(interviewId)
                .orElseThrow(() -> new NotFoundException("Candidate not found"));

        InterviewerDetails interviewer = interviewerRepo.findById(req.getInterviewerId())
                .orElseThrow(() -> new NotFoundException("Candidate not found"));

        if (!interview.getInterviewers().contains(interviewer)) {
            throw new ValidationException("Interviewer did not participate in this interview");
        }

        if (feedbackRepo.existsByInterviewIdAndInterviewerId(interviewId, req.getInterviewerId())) {
            throw new ValidationException("Feedback already submitted by this interviewer");
        }

        Feedback feedback = new Feedback();
        feedback.setInterview(interview);
        feedback.setInterviewer(interviewer);
        feedback.setRating(req.getRating());
        feedback.setComments(req.getComments());
        feedback.setSubmittedAt(LocalDateTime.now());

        Feedback saved = feedbackRepo.save(feedback);

        // Optionally mark interview completed if all feedback received (business rule hook)

        return new FeedbackResponse(saved.getId(), interview.getId(), interviewer.getId(), saved.getRating());
    }

    /*@Transactional(readOnly = true)
    //public Page<InterviewSummary> searchInterviews(String interviewerName, String candidateName, InterviewStatus status, Pageable pageable) {
    public Page<InterviewSummary> searchInterviews(String interviewerName, String candidateName, InterviewStatus status, Pageable pageable) {
        Specification<Interview> spec = Specification.where(null)
                .and(hasInterviewerNameLike(interviewerName))
                .and(hasCandidateNameLike(candidateName))
                .and(hasStatus(status));
       // List<Interview> res = interviewRepo.findAll();
        return interviewRepo.findAll();

        return interviewRepo.findAll(spec, pageable).map(i ->
            new InterviewSummary(
                i.getId(),
                i.getCandidate().getFullName(),
                i.getInterviewers().stream().map(Interviewer::getFullName).toList(),
                i.getScheduledAt(),
                i.getStatus(),
                i.getType()
            )
        );
    }*/

    private Specification<Interview> hasInterviewerNameLike(String name) {
        if (name == null || name.isBlank()) return null;
        return (root, query, cb) -> {
            query.distinct(true);
            var interviewers = root.join("interviewers");
            return cb.like(cb.lower(interviewers.get("fullName")), "%" + name.toLowerCase() + "%");
        };
    }

    private Specification<Object> hasCandidateNameLike(String name) {
        if (name == null || name.isBlank()) return null;
        return (root, query, cb) -> {
            var candidate = root.join("candidate");
            return cb.like(cb.lower(candidate.get("fullName")), "%" + name.toLowerCase() + "%");
        };
    }

    private Specification<Interview> hasStatus(InterviewStatus status) {
        if (status == null) return null;
        return (root, query, cb) -> cb.equal(root.get("status"), status);
    }
}