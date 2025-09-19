package com.example.project2.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Application {

    @Id
    @GeneratedValue(strategy =  GenerationType.IDENTITY)
    private long id;
    private String job_id;
    private long candidate_id;

    public Application(long id, String job_id, long candidate_id) {
        this.id = id;
        this.job_id = job_id;
        this.candidate_id = candidate_id;
    }

    public Application() {
        super();
    }


    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getJob_id() {
        return job_id;
    }

    public void setJob_id(String job_id) {
        this.job_id = job_id;
    }


    public long getCandidate_id() {
        return candidate_id;
    }

    public void setCandidate_id(long candidate_id) {
        this.candidate_id = candidate_id;
    }

    @Override
    public String toString() {
        return "Application{" +
                "id=" + id +
                ", job_id='" + job_id + '\'' +
                ", candidate_id=" + candidate_id +
                '}';
    }
}
