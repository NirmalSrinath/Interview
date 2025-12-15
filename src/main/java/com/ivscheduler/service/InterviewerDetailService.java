package com.ivscheduler.service;

import com.ivscheduler.customeexception.DataAlreadyExistException;
import com.ivscheduler.customeexception.NotFoundException;
import com.ivscheduler.entity.InterviewerDetails;
import com.ivscheduler.repository.InterviewerDetailsRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class InterviewerDetailService {

    private final InterviewerDetailsRepository interviewerDetailsRepo;

    public InterviewerDetailService(InterviewerDetailsRepository interviewerDetailsRepo) {
        this.interviewerDetailsRepo = interviewerDetailsRepo;
    }

    public List<InterviewerDetails> getAllInterviewers() {
        return interviewerDetailsRepo.findAll();
    }

    public InterviewerDetails getInterviewerById(Long id) {
        return interviewerDetailsRepo.findById(id)
                .orElseThrow(() -> new NotFoundException("Interviewer not found with id: " + id));
    }

    public InterviewerDetails saveInterviewer(InterviewerDetails interviewer) {
        if(interviewerDetailsRepo.findByEmail(interviewer.getEmail()).isPresent()){
            throw new DataAlreadyExistException(
                    String.format("Duplicate entry: user record with this email ID - %s exists.", interviewer.getEmail()));
        }
        return interviewerDetailsRepo.save(interviewer);
    }

    public void deleteInterviewer(Long id) {
        interviewerDetailsRepo.deleteById(id);
    }

    public InterviewerDetails updateCandidate(InterviewerDetails interviewerDetails, Long id) {
        getInterviewerById(id);
        interviewerDetails.setId(id);
        return interviewerDetailsRepo.save(interviewerDetails);
    }
}