package com.ivscheduler.model;

import com.ivscheduler.model.enums.FeedbackRating;


public final record FeedbackResponse2(
    Integer prodectId,
    String prodectName,
    Integer size
) {}
