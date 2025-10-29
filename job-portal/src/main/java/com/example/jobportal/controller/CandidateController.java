package com.example.jobportal.controller;

import com.example.jobportal.model.Candidate;
import com.example.jobportal.repository.CandidateRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import com.example.jobportal.security.UserPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/candidates")
public class CandidateController {

    private final CandidateRepository candidateRepository;

    public CandidateController(CandidateRepository candidateRepository){
        this.candidateRepository = candidateRepository;
    }

    @GetMapping("/profile")
    public ResponseEntity<?> getProfile(@AuthenticationPrincipal UserPrincipal user){
        Optional<Candidate> c = candidateRepository.findByEmail(user.getUsername());
        return c.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PutMapping("/profile")
    public ResponseEntity<?> updateProfile(@AuthenticationPrincipal UserPrincipal user, @RequestBody Candidate update){
        Optional<Candidate> opt = candidateRepository.findByEmail(user.getUsername());
        if(opt.isEmpty()) return ResponseEntity.notFound().build();
        Candidate c = opt.get();
        c.setName(update.getName()); c.setExperience(update.getExperience()); c.setSkills(update.getSkills()); c.setLocation(update.getLocation());
        candidateRepository.save(c);
        return ResponseEntity.ok(c);
    }
}
