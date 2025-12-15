package com.ivscheduler.entity;

import com.ivscheduler.model.enums.InterviewerRole;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "interviewer_details")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class InterviewerDetails {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String email;
    private String fullName;
    @Enumerated(EnumType.STRING)
    private InterviewerRole role;
    private String mobileNumber;
    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createDate;
    @UpdateTimestamp
    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updateDate;

}
