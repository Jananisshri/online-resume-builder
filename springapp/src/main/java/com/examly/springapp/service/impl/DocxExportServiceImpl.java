package com.examly.springapp.service.impl;

import com.examly.springapp.model.*;
import com.examly.springapp.repository.ResumeRepository;
import com.examly.springapp.service.DocxExportService;

import org.apache.poi.xwpf.usermodel.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

@Service
public class DocxExportServiceImpl implements DocxExportService {

    @Autowired
    private ResumeRepository resumeRepository;

    @Override
    public ByteArrayInputStream exportResumeToDocx(Long resumeId) {

        Resume resume = resumeRepository.findById(resumeId)
                .orElseThrow(() -> new RuntimeException("Resume not found"));

        try (XWPFDocument document = new XWPFDocument()) {

            XWPFParagraph title = document.createParagraph();
            title.setAlignment(ParagraphAlignment.CENTER);
            XWPFRun titleRun = title.createRun();
            titleRun.setBold(true);
            titleRun.setFontSize(20);
            titleRun.setText("Resume");

            User user = resume.getUser();
            addHeading(document, "Personal Information");
            addLine(document, "Name : " + user.getFirstName() + " " + user.getLastName());
            addLine(document, "Email : " + user.getEmail());
            addLine(document, "Phone : " + user.getPhoneNumber());
            addLine(document, "Summary :");
            addLine(document, user.getProfessionalSummary());

            addHeading(document, "Education");
            for (Education e : resume.getEducations()) {
                addLine(document, e.getDegree() + " - " + e.getInstitution());
                addLine(document, e.getStartYear() + " - " + e.getEndYear());
                addEmpty(document);
            }

            addHeading(document, "Experience");
            for (Experience e : resume.getExperiences()) {
                addLine(document, e.getJobTitle() + " @ " + e.getCompanyName());
                addLine(document, e.getStartDate() + " - " + e.getEndDate());
                addLine(document, e.getDescription());
                addEmpty(document);
            }

            addHeading(document, "Skills");
            for (Skill s : resume.getSkills()) {
                addLine(document, s.getSkillName() + " (" + s.getProficiencyLevel() + ")");
            }

            addHeading(document, "Projects");
            for (Project p : resume.getProjects()) {
                addLine(document, p.getProjectTitle());
                addLine(document, p.getDescription());
                addLine(document, p.getTechnologiesUsed());
                addEmpty(document);
            }

            addHeading(document, "Certifications");
            for (Certification c : resume.getCertifications()) {
                addLine(document, c.getCertificationName());
                addLine(document, c.getIssuingOrganization());
                addEmpty(document);
            }

            ByteArrayOutputStream out = new ByteArrayOutputStream();
            document.write(out);
            return new ByteArrayInputStream(out.toByteArray());

        } catch (IOException e) {
            throw new RuntimeException("Error generating DOCX", e);
        }
    }

    private void addHeading(XWPFDocument document, String text) {
        XWPFRun run = document.createParagraph().createRun();
        run.setBold(true);
        run.setFontSize(16);
        run.setText(text);
    }

    private void addLine(XWPFDocument document, String text) {
        XWPFRun run = document.createParagraph().createRun();
        run.setFontSize(12);
        run.setText(text);
    }

    private void addEmpty(XWPFDocument document) {
        document.createParagraph();
    }
}
