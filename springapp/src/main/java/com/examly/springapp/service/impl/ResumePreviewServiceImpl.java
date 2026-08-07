package com.examly.springapp.service.impl;

import com.examly.springapp.dto.*;
import com.examly.springapp.model.Resume;
import com.examly.springapp.repository.ResumeRepository;
import com.examly.springapp.service.ResumePreviewService;
import com.examly.springapp.service.ResumeService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.stream.Collectors;

@Service
public class ResumePreviewServiceImpl implements ResumePreviewService {

    @Autowired
    private ResumeService resumeService;

    @Autowired
    private ResumeRepository resumeRepository;

    @Autowired
    private ModelMapper modelMapper;

    @Override
    @Transactional(readOnly = true)
    public ResumePreviewDTO getResumePreview(Long resumeId, String email) {
        Resume resume = resumeService.getResume(resumeId, email);
        return buildPreview(resume);
    }

    @Override
    @Transactional(readOnly = true)
    public ResumePreviewDTO getSharedResumePreview(String shareToken) {
        Resume resume = resumeRepository.findByShareToken(shareToken)
                .orElseThrow(() -> new RuntimeException("Shared resume not found"));

        if (!Boolean.TRUE.equals(resume.getShared())) {
            throw new RuntimeException("Resume is not shared");
        }

        return buildPreview(resume);
    }

    private ResumePreviewDTO buildPreview(Resume resume) {
        ResumePreviewDTO preview = new ResumePreviewDTO();

        ResumeDTO resumeDTO = new ResumeDTO();
        resumeDTO.setId(resume.getId());
        resumeDTO.setTitle(resume.getTitle());
        resumeDTO.setSummary(resume.getSummary());
        resumeDTO.setStatus(resume.getStatus());
        if (resume.getUser() != null) {
            resumeDTO.setUserId(resume.getUser().getId());
        }
        if (resume.getTemplate() != null) {
            resumeDTO.setTemplateId(resume.getTemplate().getId());
        }
        preview.setResume(resumeDTO);

        preview.setEducations(
                resume.getEducations()
                        .stream()
                        .map(e -> modelMapper.map(e, EducationDTO.class))
                        .collect(Collectors.toList()));

        preview.setExperiences(
                resume.getExperiences()
                        .stream()
                        .map(e -> modelMapper.map(e, ExperienceDTO.class))
                        .collect(Collectors.toList()));

        preview.setSkills(
                resume.getSkills()
                        .stream()
                        .map(s -> modelMapper.map(s, SkillDTO.class))
                        .collect(Collectors.toList()));

        preview.setProjects(
                resume.getProjects()
                        .stream()
                        .map(p -> modelMapper.map(p, ProjectDTO.class))
                        .collect(Collectors.toList()));

        preview.setCertifications(
                resume.getCertifications()
                        .stream()
                        .map(c -> modelMapper.map(c, CertificationDTO.class))
                        .collect(Collectors.toList()));

        return preview;
    }
}
