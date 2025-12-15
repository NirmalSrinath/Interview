package com.ivscheduler.repository;

import com.ivscheduler.entity.InterviewerDetails;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface InterviewerDetailsRepository extends JpaRepository<InterviewerDetails, Long> {

    Optional<InterviewerDetails> findByEmail(String email);

    Optional<List<InterviewerDetails>> findByIdIn(List<Long> interviewerIds);
}
