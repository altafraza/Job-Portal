package com.example.jobportal.controller;

import com.example.jobportal.dto.*;
import com.example.jobportal.model.Candidate;
import com.example.jobportal.model.Recruiter;
import com.example.jobportal.repository.CandidateRepository;
import com.example.jobportal.repository.RecruiterRepository;
import com.example.jobportal.security.JwtUtil;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final CandidateRepository candidateRepository;
    private final RecruiterRepository recruiterRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtUtil jwtUtil;

    public AuthController(CandidateRepository candidateRepository, RecruiterRepository recruiterRepository,
                          PasswordEncoder passwordEncoder, AuthenticationManager authenticationManager, JwtUtil jwtUtil){
        this.candidateRepository = candidateRepository;
        this.recruiterRepository = recruiterRepository;
        this.passwordEncoder = passwordEncoder;
        this.authenticationManager = authenticationManager;
        this.jwtUtil = jwtUtil;
    }

    @PostMapping("/register/candidate")
    public ResponseEntity<?> registerCandidate(@RequestBody @Valid RegisterCandidateRequest req){
        if(candidateRepository.findByEmail(req.email()).isPresent()) return ResponseEntity.badRequest().body("Email already exists");
        Candidate c = new Candidate();
        c.setName(req.name()); c.setEmail(req.email()); c.setPassword(passwordEncoder.encode(req.password()));
        c.setExperience(req.experience()); c.setSkills(req.skills()); c.setLocation(req.location());
        candidateRepository.save(c);
        return ResponseEntity.ok("Candidate registered");
    }

    @PostMapping("/register/recruiter")
    public ResponseEntity<?> registerRecruiter(@RequestBody @Valid RegisterRecruiterRequest req){
        if(recruiterRepository.findByEmail(req.email()).isPresent()) return ResponseEntity.badRequest().body("Email already exists");
        Recruiter r = new Recruiter();
        r.setName(req.name()); r.setCompany(req.company()); r.setEmail(req.email()); r.setPassword(passwordEncoder.encode(req.password()));
        recruiterRepository.save(r);
        return ResponseEntity.ok("Recruiter registered");
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody AuthRequest req){
        authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(req.email(), req.password()));
        var c = candidateRepository.findByEmail(req.email());
        String role = c.isPresent() ? "ROLE_CANDIDATE" : recruiterRepository.findByEmail(req.email()).isPresent() ? "ROLE_RECRUITER" : "";
        String token = jwtUtil.generateToken(req.email(), role);
        return ResponseEntity.ok(new AuthResponse(token));
    }
}
