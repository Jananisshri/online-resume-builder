package com.examly.springapp.service.impl;

import com.examly.springapp.model.Resume;
import com.examly.springapp.repository.ResumeRepository;
import com.examly.springapp.service.ResumeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ResumeServiceImpl implements ResumeService {

    @Autowired
    private ResumeRepository resumeRepository;

    @Override
    public Resume saveResume(Resume resume) {
        return resumeRepository.save(resume);
    }

    @Override
    public List<Resume> getAllResumes() {
        return resumeRepository.findAll();
    }

    @Override
    public Optional<Resume> getResumeById(Long id) {
        return resumeRepository.findById(id);
    }

    @Override
    public Resume updateResume(Long id, Resume resume) {
        resume.setId(id);
        return resumeRepository.save(resume);
    }

    @Override
    public void deleteResume(Long id) {
        resumeRepository.deleteById(id);
    }
}