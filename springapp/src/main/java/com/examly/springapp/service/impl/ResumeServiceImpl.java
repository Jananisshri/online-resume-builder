package com.examly.springapp.service.impl;

import com.examly.springapp.model.Resume;
import com.examly.springapp.model.User;
import com.examly.springapp.repository.ResumeRepository;
import com.examly.springapp.repository.UserRepository;
import com.examly.springapp.service.ResumeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
public class ResumeServiceImpl implements ResumeService {

    @Autowired
    private ResumeRepository resumeRepository;

    @Autowired
    private UserRepository userRepository;

    @Override
    @Transactional
    public Resume createResume(Resume resume, String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));
        resume.setUser(user);
        return resumeRepository.save(resume);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Resume> getMyResumes(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));
        return resumeRepository.findByUser(user);
    }

    @Override
    @Transactional(readOnly = true)
    public Resume getResume(Long id, String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));
        return resumeRepository.findByIdAndUser(id, user)
                .orElseThrow(() -> new RuntimeException("Resume not found"));
    }

    @Override
    @Transactional
    public Resume updateResume(Long id, Resume resume, String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));
        Resume existing = resumeRepository.findByIdAndUser(id, user)
                .orElseThrow(() -> new RuntimeException("Resume not found"));
        existing.setTitle(resume.getTitle());
        existing.setSummary(resume.getSummary());
        existing.setStatus(resume.getStatus());
        existing.setTemplate(resume.getTemplate());
        return resumeRepository.save(existing);
    }

    @Override
    @Transactional
    public void deleteResume(Long id, String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));
        Resume resume = resumeRepository.findByIdAndUser(id, user)
                .orElseThrow(() -> new RuntimeException("Resume not found"));
        resumeRepository.delete(resume);
    }

    @Override
    @Transactional
    public Resume duplicateResume(Long resumeId, String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));
        Resume original = resumeRepository.findByIdAndUser(resumeId, user)
                .orElseThrow(() -> new RuntimeException("Resume not found"));
        Resume copy = new Resume();
        copy.setTitle(original.getTitle() + " (Copy)");
        copy.setSummary(original.getSummary());
        copy.setStatus(original.getStatus());
        copy.setTemplate(original.getTemplate());
        copy.setUser(user);
        return resumeRepository.save(copy);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Resume> searchResumes(String title) {
        return resumeRepository.findByTitleContainingIgnoreCase(title);
    }

    @Override
    @Transactional
    public String shareResume(Long resumeId, String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));
        Resume resume = resumeRepository.findByIdAndUser(resumeId, user)
                .orElseThrow(() -> new RuntimeException("Resume not found"));
        if (resume.getShareToken() == null || resume.getShareToken().isBlank()) {
            resume.setShareToken(UUID.randomUUID().toString());
        }
        resume.setShared(true);
        resumeRepository.save(resume);
        return resume.getShareToken();
    }

    @Override
    @Transactional(readOnly = true)
    public Resume getSharedResume(String shareToken) {
        Resume resume = resumeRepository.findByShareToken(shareToken)
                .orElseThrow(() -> new RuntimeException("Shared resume not found"));
        if (!Boolean.TRUE.equals(resume.getShared())) {
            throw new RuntimeException("Resume is not shared");
        }
        return resume;
    }
}
