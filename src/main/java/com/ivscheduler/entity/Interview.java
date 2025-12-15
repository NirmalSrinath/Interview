package com.ivscheduler.entity;

import com.ivscheduler.model.enums.InterviewStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Interview {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String location;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private String notes;
    private String type;
    private LocalDateTime scheduledAt;
    private Integer durationMinutes;

    @Enumerated(EnumType.STRING)
    private InterviewStatus status;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "candidate_id")
    private CandidateEntity candidate;

    @ManyToMany
    @JoinTable(
        name = "interview_interviewers",
        joinColumns = @JoinColumn(name = "interview_id"),
        inverseJoinColumns = @JoinColumn(name = "interviewer_id")
    )
    private Set<InterviewerDetails> interviewers = new HashSet<>();

    @OneToOne(mappedBy = "interview", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private Feedback feedback;

    // Getters, setters, constructors omitted for brevity
}
