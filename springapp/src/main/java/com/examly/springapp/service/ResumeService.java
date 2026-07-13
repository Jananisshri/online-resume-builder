package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Resume;
import com.examly.springapp.repository.ResumeRepository;

@Service
public class ResumeService {
    
    @Autowired
    private ResumeRepository rep;
    
    public Resume saveResume(Resume res) {
        return rep.save(res);
    }

    public List<Resume> getAllResumes() {
        return rep.findAll();
    }

    public Resume getResume(Long id) {
        return rep.findById(id).orElse(null);
    }

    public void deleteResume(Long id) {
        rep.deleteById(id);
    }
}
