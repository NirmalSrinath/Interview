package com.ivscheduler.model;

import com.ivscheduler.model.enums.InterviewStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

public record ScheduleInterviewResponse(Long interviewId, InterviewStatus status, LocalDateTime scheduledAt){
}
