package com.examly.springapp.model;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.Column;
import javax.persistence.ElementCollection;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

@Entity
public class Resume {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(nullable = false)
    private String fullName;

    @Column(nullable = false)
    private String email;

    @Column(nullable = false)
    private String phone;

    @Column(nullable = false)
    private String summary;

    @ElementCollection
    private List<String> skills = new ArrayList<>();

    @ElementCollection
    private List<String> education = new ArrayList<>();

    @ElementCollection
    private List<String> experience = new ArrayList<>();

    public Resume() {}

    public Resume(Long id, String fullName, String email, String phone, String summary, List<String> skills, List<String> education, List<String> experience) {
        this.id = id;
        this.fullName = fullName;
        this.email = email;
        this.phone = phone;
        this.summary = summary;
        this.skills = skills;
        this.education = education;
        this.experience = experience;
    }

    public Long getId() {return this.id;}
    public void setId(Long id) {this.id = id;}

    public String getFullName() {return this.fullName;}
    public void setFullName(String fullName) {this.fullName = fullName;}

    public String getEmail() {return this.email;}
    public void setEmail(String email) {this.email = email;}

    public String getPhone() {return this.phone;}
    public void setPhone(String phone) {this.phone = phone;}

    public String getSummary() {return this.summary;}
    public void setSummary(String summary) {this.summary = summary;}

    public List<String> getSkills() {return this.skills;}
    public void setSkills(List<String> skills) {this.skills = skills;}

    public List<String> getEducation() {return this.education;}
    public void setEducation(List<String> education) {this.education = education;}

    public List<String> getExperience() {return this.experience;}
    public void setExperience(List<String> experience) {this.experience = experience;}
}
