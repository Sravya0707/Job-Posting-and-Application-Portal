package com.example.project2.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Jobs {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private long id;
    private String title;
    private String description;
    private String required_skills;
    private String recruiter_id;


    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getRequired_skills() {
        return required_skills;
    }

    public void setRequired_skills(String required_skills) {
        this.required_skills = required_skills;
    }

    public String getRecruiter_id() {
        return recruiter_id;
    }

    public void setRecruiter_id(String recruiter_id) {
        this.recruiter_id = recruiter_id;
    }

    public Jobs(long id, String title, String description, String required_skills, String recruiter_id) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.required_skills = required_skills;
        this.recruiter_id = recruiter_id;
    }

    public Jobs() {
        super();
    }

    @Override
    public String toString() {
        return "jobs{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", description='" + description + '\'' +
                ", required_skills='" + required_skills + '\'' +
                ", recruiter_id='" + recruiter_id + '\'' +
                '}';
    }
}
