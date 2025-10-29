package com.example.jobportal.controller;

import com.example.jobportal.model.Job;
import com.example.jobportal.model.JobApplication;
import com.example.jobportal.model.Recruiter;
import com.example.jobportal.repository.JobApplicationRepository;
import com.example.jobportal.repository.JobRepository;
import com.example.jobportal.repository.RecruiterRepository;
import com.example.jobportal.repository.CandidateRepository;
import com.example.jobportal.model.Candidate;
import com.example.jobportal.security.UserPrincipal;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/jobs")
public class JobController {

    private final JobRepository jobRepository;
    private final RecruiterRepository recruiterRepository;
    private final CandidateRepository candidateRepository;
    private final JobApplicationRepository applicationRepository;

    public JobController(JobRepository jobRepository, RecruiterRepository recruiterRepository,
                         CandidateRepository candidateRepository, JobApplicationRepository applicationRepository){
        this.jobRepository = jobRepository; this.recruiterRepository = recruiterRepository;
        this.candidateRepository = candidateRepository; this.applicationRepository = applicationRepository;
    }

    @GetMapping
    public List<Job> listAll(){ return jobRepository.findAll(); }

    @GetMapping("/search")
    public List<Job> search(@RequestParam(required = false, defaultValue = "") String skill,
                            @RequestParam(required = false, defaultValue = "") String location){
        return jobRepository.findByRequiredSkillsContainingIgnoreCaseAndLocationContainingIgnoreCase(skill, location);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getJob(@PathVariable Long id){
        return jobRepository.findById(id).map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping("/{id}/apply")
    @PreAuthorize("hasRole('CANDIDATE')")
    public ResponseEntity<?> apply(@PathVariable Long id, @AuthenticationPrincipal UserPrincipal user){
        Optional<Job> jobOpt = jobRepository.findById(id);
        if(jobOpt.isEmpty()) return ResponseEntity.notFound().build();
        Optional<Candidate> candOpt = candidateRepository.findByEmail(user.getUsername());
        if(candOpt.isEmpty()) return ResponseEntity.status(403).body("Candidate not found");
        JobApplication app = new JobApplication();
        app.setJobId(id);
        app.setCandidateId(candOpt.get().getId());
        applicationRepository.save(app);
        return ResponseEntity.ok("Applied");
    }

    @PostMapping
    @PreAuthorize("hasRole('RECRUITER')")
    public ResponseEntity<?> postJob(@RequestBody Job job, @AuthenticationPrincipal UserPrincipal user){
        Optional<Recruiter> r = recruiterRepository.findByEmail(user.getUsername());
        if(r.isEmpty()) return ResponseEntity.status(403).body("Recruiter not found");
        job.setPostedBy(r.get());
        jobRepository.save(job);
        return ResponseEntity.ok(job);
    }

    @GetMapping("/mine")
    @PreAuthorize("hasRole('RECRUITER')")
    public ResponseEntity<?> myJobs(@AuthenticationPrincipal UserPrincipal user){
        Optional<Recruiter> r = recruiterRepository.findByEmail(user.getUsername());
        if(r.isEmpty()) return ResponseEntity.status(403).body("Recruiter not found");
        return ResponseEntity.ok(jobRepository.findByPostedById(r.get().getId()));
    }

    @GetMapping("/applications/{jobId}")
    @PreAuthorize("hasRole('RECRUITER')")
    public ResponseEntity<?> getApplicants(@PathVariable Long jobId, @AuthenticationPrincipal UserPrincipal user){
        Optional<Recruiter> r = recruiterRepository.findByEmail(user.getUsername());
        if(r.isEmpty()) return ResponseEntity.status(403).body("Recruiter not found");
        List<JobApplication> apps = applicationRepository.findByJobId(jobId);
        return ResponseEntity.ok(apps);
    }
}
