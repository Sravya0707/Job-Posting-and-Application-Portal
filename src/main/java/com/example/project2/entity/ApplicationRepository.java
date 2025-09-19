package com.example.project2.entity;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class ApplicationRepository {
    private final JdbcTemplate jdbcTemplate;

    public ApplicationRepository(JdbcTemplate jdbcTemplate){

        this.jdbcTemplate = jdbcTemplate;
    }

    public int applyForJob(Long candidateId, String jobId) {
        String sql = "INSERT INTO application(candidate_id, job_id) VALUES (?, ?)";
        return jdbcTemplate.update(sql, candidateId, jobId);
    }

    public List<Candidates> getCandidatesByJobId(String jobId) {
        String sql = """
            SELECT c.id, c.name, c.email, c.phone, c.current_status, c.resume_link
            FROM candidates c
            INNER JOIN application a ON c.id = a.candidate_id
            INNER JOIN jobs j ON a.job_id = j.id
            WHERE j.id = ?
        """;

        return jdbcTemplate.query(sql, (rs, rowNum) -> {
            Candidates candidate = new Candidates();
            candidate.setId(rs.getLong("id"));
            candidate.setName(rs.getString("name"));
            candidate.setEmail(rs.getString("email"));
            candidate.setPhone(rs.getString("phone"));
            candidate.setCurrent_status(rs.getString("current_status"));
            candidate.setResume_link(rs.getString("resume_link"));
            return candidate;
        }, jobId);
    }

}
