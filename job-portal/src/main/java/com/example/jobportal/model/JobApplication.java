package com.example.jobportal.model;

import jakarta.persistence.*;
import java.time.Instant;

@Entity
public class JobApplication {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long jobId;
    private Long candidateId;
    private Instant appliedAt = Instant.now();

    // getters and setters
    public Long getId(){return id;}
    public void setId(Long id){this.id=id;}
    public Long getJobId(){return jobId;}
    public void setJobId(Long jobId){this.jobId=jobId;}
    public Long getCandidateId(){return candidateId;}
    public void setCandidateId(Long candidateId){this.candidateId=candidateId;}
    public Instant getAppliedAt(){return appliedAt;}
    public void setAppliedAt(Instant appliedAt){this.appliedAt=appliedAt;}
}
