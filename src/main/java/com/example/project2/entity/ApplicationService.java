package com.example.project2.entity;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ApplicationService {

    private final ApplicationRepository applicationRepository;

    public ApplicationService(ApplicationRepository applicationRepository) {
        this.applicationRepository = applicationRepository;
    }

    public void applyForJob(Long candidateId, String jobId) {
        applicationRepository.applyForJob(candidateId, jobId);
    }

    public List<Candidates> getCandidatesByJob(String jobId) {
        System.out.println("getCandidatesByJob "+jobId);
        return applicationRepository.getCandidatesByJobId(jobId);
    }


}
