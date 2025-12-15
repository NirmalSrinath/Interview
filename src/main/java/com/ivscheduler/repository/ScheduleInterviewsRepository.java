package com.ivscheduler.repository;

import com.ivscheduler.entity.InterviewSchedule;
import com.ivscheduler.entity.ScheduleInterviews;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface ScheduleInterviewsRepository extends JpaRepository<ScheduleInterviews, Long> {

    Optional<List<ScheduleInterviews>> findByIdInAndStartDateBetween(List<Long> interviewerIds, LocalDateTime with, LocalDateTime with1);
}
