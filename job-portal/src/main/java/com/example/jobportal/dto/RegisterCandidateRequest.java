package com.example.jobportal.dto;

public record RegisterCandidateRequest(String name, String email, String password, String experience, String skills, String location) {}
