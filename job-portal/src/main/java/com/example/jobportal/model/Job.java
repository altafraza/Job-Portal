package com.example.jobportal.model;

import jakarta.persistence.*;

@Entity
public class Job {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String title;
    @Column(length = 2000)
    private String description;
    private String requiredSkills;
    private String experienceRequired;
    private String location;

    @ManyToOne
    private Recruiter postedBy;

    // getters and setters
    public Long getId(){return id;}
    public void setId(Long id){this.id=id;}
    public String getTitle(){return title;}
    public void setTitle(String title){this.title=title;}
    public String getDescription(){return description;}
    public void setDescription(String description){this.description=description;}
    public String getRequiredSkills(){return requiredSkills;}
    public void setRequiredSkills(String requiredSkills){this.requiredSkills=requiredSkills;}
    public String getExperienceRequired(){return experienceRequired;}
    public void setExperienceRequired(String experienceRequired){this.experienceRequired=experienceRequired;}
    public String getLocation(){return location;}
    public void setLocation(String location){this.location=location;}
    public Recruiter getPostedBy(){return postedBy;}
    public void setPostedBy(Recruiter postedBy){this.postedBy=postedBy;}
}
