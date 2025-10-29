package com.example.jobportal.security;

import com.example.jobportal.model.Candidate;
import com.example.jobportal.model.Recruiter;
import com.example.jobportal.repository.CandidateRepository;
import com.example.jobportal.repository.RecruiterRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    private final CandidateRepository candidateRepository;
    private final RecruiterRepository recruiterRepository;

    public CustomUserDetailsService(CandidateRepository candidateRepository, RecruiterRepository recruiterRepository){
        this.candidateRepository = candidateRepository;
        this.recruiterRepository = recruiterRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        Candidate c = candidateRepository.findByEmail(email).orElse(null);
        if(c!=null) return new UserPrincipal(c.getEmail(), c.getPassword(), "ROLE_CANDIDATE");
        Recruiter r = recruiterRepository.findByEmail(email).orElse(null);
        if(r!=null) return new UserPrincipal(r.getEmail(), r.getPassword(), "ROLE_RECRUITER");
        throw new UsernameNotFoundException("User not found: " + email);
    }
}
