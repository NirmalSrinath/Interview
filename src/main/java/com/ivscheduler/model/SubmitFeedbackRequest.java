package com.ivscheduler.model;

import com.ivscheduler.model.enums.FeedbackRating;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SubmitFeedbackRequest{
    private Long interviewerId;
    private FeedbackRating rating;
    private String comments;
}

