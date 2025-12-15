package com.ivscheduler.repository;

import com.ivscheduler.entity.Feedback;
import com.ivscheduler.entity.Interview;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FeedbackRepository extends JpaRepository<Feedback, Long> {
    boolean existsByInterviewIdAndInterviewerId(Long interviewId, Long interviewerId);

}
