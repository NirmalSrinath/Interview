package com.ivscheduler.service;

import com.ivscheduler.customeexception.DataAlreadyExistException;
import com.ivscheduler.customeexception.NotFoundException;
import com.ivscheduler.entity.CandidateEntity;
import com.ivscheduler.model.Candidate;
import com.ivscheduler.repository.CandidateRepository;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CandidateService {

    private final CandidateRepository candidateRepository;

    @Autowired
    public CandidateService(CandidateRepository candidateRepository) {
        this.candidateRepository = candidateRepository;
    }

    public CandidateEntity createCandidate(Candidate candidate) {
        candidate.setId(null);
        if(candidateRepository.findByEmail(candidate.getEmail()).isPresent()){
            throw new DataAlreadyExistException(
                    String.format("Duplicate entry: user record with this email ID - %s exists.", candidate.getEmail()));
        }
        return createOrUpdateCandidate(candidate);
    }
    public CandidateEntity updateCandidate(Candidate candidate) {
        if (!getCandidateById(candidate.getId()).isPresent()) {
            new NotFoundException(String.format("No candidate exists with the provided ID : %s", candidate.getId()));
        }
        if(candidateRepository.findByEmail(candidate.getEmail()).isPresent()){
            throw new DataAlreadyExistException(
                    String.format("Duplicate entry: user record with this email ID - %s exists.", candidate.getEmail()));
        }
        return createOrUpdateCandidate(candidate);
    }
    public CandidateEntity createOrUpdateCandidate(Candidate candidate) {
        CandidateEntity candidateEntity = new CandidateEntity();
        BeanUtils.copyProperties(candidate, candidateEntity);
        return candidateRepository.save(candidateEntity);
    }

    // GET by ID
    public Optional<CandidateEntity> getCandidateById(Long id) {
        return candidateRepository.findById(id);
    }

    // GET ALL
    public List<CandidateEntity> getAllCandidates() {
        return candidateRepository.findAll();
    }

    // DELETE
    public void deleteCandidate(Long id) {
        candidateRepository.deleteById(id);
    }
}
