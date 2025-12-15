package com.ivscheduler.entity;

import com.ivscheduler.model.enums.InterviewStatus;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;


@Entity
@Table(name = "schedule_interviews")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ScheduleInterviews {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private InterviewStatus status;
    private LocalDateTime startDate;
    private LocalDateTime endDate;
    @NotNull(message = "interviewer Id cannot be null")
    @Column(name = "interviewer_id")
    private Long interviewerId;
    @NotNull(message = "Candidate Id list cannot be null")
    private Long candidateId;
    private Long scheduleInterviewsId;
}
