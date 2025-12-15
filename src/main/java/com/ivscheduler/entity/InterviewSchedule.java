package com.ivscheduler.entity;


import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import com.ivscheduler.model.enums.InterviewStatus;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;


@Entity
@Table(name = "interview_schedule")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class InterviewSchedule {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long interviewId;
    private InterviewStatus status;
    private LocalDateTime scheduledAt;
    @NotNull(message = "Candidate Email cannot be null")
    private String candidateEmail;
    @NotNull(message = "Interviewer Email list cannot be null")
    @Size(min = 1, message = "Interviewer Email list must contain at least one element")
    private List<String> interviewerEmail;
    @NotNull(message = "Candidate Id list cannot be null")
    private Long candidateId;
    @NotNull(message = "Candidate Id list cannot be null")
    @Size(min = 1, message = "Candidate Id list must contain at least one element")
    private List<Long> interviewerIds;
    @NotNull(message = "Duration list cannot be null")
    private Integer duration;
    @NotNull(message = "Skills list cannot be null")
    @Size(min = 1, message = "Skills list must contain at least one element")
    private List<String> skills;
    @NotNull(message = "Band cannot be null")
    private String band;
    @NotNull(message = "Recruiter Name cannot be null")
    private String recruiterName;
    /*@OneToMany(mappedBy = "interviewSchedule", fetch = FetchType.LAZY, cascade = CascadeType.ALL, orphanRemoval = true)
   // @JsonManagedReference
    @JsonIgnore
    private Set<ScheduleInterviews> scheduleInterviews = new HashSet<>();*/
}
