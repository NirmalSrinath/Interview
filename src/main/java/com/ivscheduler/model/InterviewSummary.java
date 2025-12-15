package com.ivscheduler.model;

import com.ivscheduler.model.enums.InterviewStatus;
import com.ivscheduler.model.enums.InterviewType;

import java.time.LocalDateTime;
import java.util.List;

public record InterviewSummary(
    Long id,
    String candidateName,
    List<String> interviewerNames,
    LocalDateTime scheduledAt,
    InterviewStatus status,
    String type
) {}
