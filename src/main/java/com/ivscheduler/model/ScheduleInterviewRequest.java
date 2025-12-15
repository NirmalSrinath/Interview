package com.ivscheduler.model;


import com.fasterxml.jackson.annotation.JsonFormat;
import com.ivscheduler.model.enums.InterviewStatus;
import com.ivscheduler.model.enums.InterviewType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ScheduleInterviewRequest {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long interviewId;
    @NotNull(message = "Candidate ID is required")
    private Long candidateId;
    @NotNull(message = "Interviewer Id list cannot be null")
    @Size(min = 1, message = "Interviewer Id list must contain at least one element")
    private List<Long> interviewerIds;
    @NotNull(message = "Scheduled date is required")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private LocalDateTime scheduledAt;
    @NotNull(message = "Duration is required")
    private Integer duration;
    private InterviewType type;
    private String location;
    private String notes;

    private InterviewStatus status;
    @NotNull(message = "Band cannot be null")
    private String band;
    @NotNull(message = "Recruiter Name cannot be null")
    private String recruiterName;
    @CreationTimestamp
    private LocalDateTime createDate;
    @UpdateTimestamp
    private LocalDateTime updateDate;
}
