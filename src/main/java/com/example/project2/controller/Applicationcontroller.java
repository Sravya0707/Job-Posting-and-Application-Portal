package com.example.project2.controller;


import com.example.project2.entity.Application;
import com.example.project2.entity.ApplicationService;
import com.example.project2.entity.Candidates;
import com.example.project2.entity.Jobs;
import com.example.project2.repo.ApplicationRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
public class Applicationcontroller {

    @Autowired
    ApplicationRepo applicationRepo;

    private final ApplicationService applicationService;

    public Applicationcontroller(ApplicationService applicationService) {
        this.applicationService = applicationService;
    }

    @PostMapping("/api/application")
    public ResponseEntity<Application> saveApplication(@RequestBody Application application){
        return new ResponseEntity<>(applicationRepo.save(application), HttpStatus.CREATED);
    }

    @GetMapping("/api/application")
    public ResponseEntity<List<Application>> getApplications() {
        return new ResponseEntity<>(applicationRepo.findAll(),HttpStatus.OK);
    }

    @GetMapping("/api/application/{id}")
    public ResponseEntity<Application> getApplication(@PathVariable long id) {
        Optional<Application> application = applicationRepo.findById(id);
        if(application.isPresent()){
            return new ResponseEntity<>(application.get(), HttpStatus.OK);
        }
        else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @DeleteMapping("/api/application/{id}")
    public ResponseEntity<Application> deleteApplication(@PathVariable long id) {
        Optional<Application> application = applicationRepo.findById(id);
        if(application.isPresent()){
            applicationRepo.deleteById(id);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }


    // Endpoint: Apply for a job
    @PostMapping("/api/{jobId}/apply/{candidateId}")
    public String applyForJob(@PathVariable String jobId, @PathVariable Long candidateId) {
        applicationService.applyForJob(candidateId, jobId);
        return "Candidate " + candidateId + " applied for Job " + jobId;
    }

    // Endpoint: Get all candidates for a job
    @GetMapping("/api/{jobId}/candidates")
    public List<Candidates> getCandidates(@PathVariable("jobId") String jobId) {
        return applicationService.getCandidatesByJob(jobId);
    }
}
