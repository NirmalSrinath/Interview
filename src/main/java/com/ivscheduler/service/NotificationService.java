package com.ivscheduler.service;

import com.ivscheduler.entity.Interview;
import org.springframework.stereotype.Service;

@Service
public class NotificationService {

    public void notifyScheduled(Interview interview) {
        // Send emails/messages to candidate and interviewers
        // In microservice architecture, publish an event to a broker instead.
    }
}