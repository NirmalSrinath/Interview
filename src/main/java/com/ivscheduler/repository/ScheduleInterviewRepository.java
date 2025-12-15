package com.ivscheduler.repository;

import com.ivscheduler.entity.InterviewSchedule;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface ScheduleInterviewRepository extends JpaRepository<InterviewSchedule, Long> {

    Optional<InterviewSchedule> findByCandidateIdAndScheduledAtBetween(Long interviewerIds, LocalDateTime startDate, LocalDateTime endDate);
}
