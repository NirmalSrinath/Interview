package com.ivscheduler.model;

import com.ivscheduler.model.enums.FeedbackRating;

public record FeedbackResponse(
    Long feedbackId,
    Long interviewId,
    Long interviewerId,
    FeedbackRating rating
) {}
