package com.example.project2.controller;


import com.example.project2.entity.Jobs;
import com.example.project2.repo.JobRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
public class Jobcontroller {

    @Autowired
    JobRepo jobRepo;

    @PostMapping("/api/jobs")
    public ResponseEntity<Jobs> savejob(@RequestBody Jobs jobs){
       return new ResponseEntity<>(jobRepo.save(jobs), HttpStatus.CREATED);
    }

    @GetMapping("/api/jobs")
    public ResponseEntity<List<Jobs>> getjobs() {
        return new ResponseEntity<>(jobRepo.findAll(),HttpStatus.OK);
    }

    @GetMapping("/api/jobs/{id}")
    public ResponseEntity<Jobs> getjob(@PathVariable long id) {
        Optional<Jobs> job = jobRepo.findById(id);
        if(job.isPresent()){
            return new ResponseEntity<>(job.get(), HttpStatus.OK);
        }
        else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @DeleteMapping("/api/jobs/{id}")
    public ResponseEntity<Jobs> deletejob(@PathVariable long id) {
        Optional<Jobs> job = jobRepo.findById(id);
        if(job.isPresent()){
            jobRepo.deleteById(id);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
}
