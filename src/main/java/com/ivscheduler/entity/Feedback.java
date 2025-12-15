package com.ivscheduler.entity;


import com.ivscheduler.model.enums.FeedbackRating;
import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.Objects;

@Entity
@Data
public class Feedback {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private Interview interview;

    @ManyToOne
    private InterviewerDetails interviewer;

    @Enumerated(EnumType.STRING)
    private FeedbackRating rating;

    @Column(length = 2000)
    private String comments;

    private LocalDateTime submittedAt;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Feedback)) return false;
        Feedback that = (Feedback) o;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() { return Objects.hash(id); }

    // getters/setters
}