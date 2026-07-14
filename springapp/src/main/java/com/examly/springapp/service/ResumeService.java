package com.examly.springapp.service;

import com.examly.springapp.model.Resume;

import java.util.List;
import java.util.Optional;

public interface ResumeService {

    Resume saveResume(Resume resume);

    List<Resume> getAllResumes();

    Optional<Resume> getResumeById(Long id);

    Resume updateResume(Long id, Resume resume);

    void deleteResume(Long id);
}