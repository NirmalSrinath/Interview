package com.ivscheduler.repository;
;
import com.ivscheduler.entity.CandidateEntity;
import com.ivscheduler.entity.Interview;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CandidateRepository extends JpaRepository<CandidateEntity, Long> {

    // Custom query for dynamic filtering based on Interviewer name or Candidate name
    @Query("SELECT i FROM Interview i JOIN i.interviewers iv JOIN i.candidate c WHERE " +
           "(:interviewerName IS NULL OR iv.name LIKE %:interviewerName%) AND " +
           "(:candidateName IS NULL OR c.name LIKE %:candidateName%)")
    Page<Interview> searchInterviews(@Param("interviewerName") String interviewerName,
                                     @Param("candidateName") String candidateName,
                                     Pageable pageable);

    Optional<CandidateEntity> findByEmail(@Param("email") String email);
}
