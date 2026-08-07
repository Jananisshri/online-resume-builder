package com.examly.springapp.service.impl;

import com.examly.springapp.model.*;
import com.examly.springapp.repository.ResumeRepository;
import com.examly.springapp.service.PdfExportService;

import com.lowagie.text.*;
import com.lowagie.text.pdf.PdfWriter;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;

@Service
public class PdfExportServiceImpl implements PdfExportService {

    @Autowired
    private ResumeRepository resumeRepository;

    @Override
    public ByteArrayInputStream exportResumeToPdf(Long resumeId) {

        Resume resume = resumeRepository.findById(resumeId)
                .orElseThrow(() -> new RuntimeException("Resume not found"));

        ByteArrayOutputStream out = new ByteArrayOutputStream();
        Document document = new Document();

        try {
            PdfWriter.getInstance(document, out);
            document.open();

            Font titleFont   = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 20);
            Font headingFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 16);
            Font normalFont  = FontFactory.getFont(FontFactory.HELVETICA, 12);

            document.add(new Paragraph("Resume", titleFont));
            document.add(new Paragraph(" "));

            User user = resume.getUser();
            document.add(new Paragraph(user.getFirstName() + " " + user.getLastName(), headingFont));
            document.add(new Paragraph(user.getEmail(), normalFont));
            document.add(new Paragraph(user.getPhoneNumber(), normalFont));
            document.add(new Paragraph(" "));
            document.add(new Paragraph("Professional Summary", headingFont));
            document.add(new Paragraph(user.getProfessionalSummary(), normalFont));
            document.add(new Paragraph(" "));

            document.add(new Paragraph("Education", headingFont));
            for (Education e : resume.getEducations()) {
                document.add(new Paragraph(e.getDegree() + " - " + e.getInstitution(), normalFont));
                document.add(new Paragraph(e.getStartYear() + " - " + e.getEndYear(), normalFont));
                document.add(new Paragraph(" "));
            }

            document.add(new Paragraph("Experience", headingFont));
            for (Experience e : resume.getExperiences()) {
                document.add(new Paragraph(e.getJobTitle() + " @ " + e.getCompanyName(), normalFont));
                document.add(new Paragraph(e.getStartDate() + " - " + e.getEndDate(), normalFont));
                document.add(new Paragraph(e.getDescription()));
                document.add(new Paragraph(" "));
            }

            document.add(new Paragraph("Skills", headingFont));
            for (Skill s : resume.getSkills()) {
                document.add(new Paragraph(s.getSkillName() + " (" + s.getProficiencyLevel() + ")", normalFont));
            }
            document.add(new Paragraph(" "));

            document.add(new Paragraph("Projects", headingFont));
            for (Project p : resume.getProjects()) {
                document.add(new Paragraph(p.getProjectTitle(), normalFont));
                document.add(new Paragraph(p.getDescription(), normalFont));
                document.add(new Paragraph(p.getTechnologiesUsed(), normalFont));
                document.add(new Paragraph(" "));
            }

            document.add(new Paragraph("Certifications", headingFont));
            for (Certification c : resume.getCertifications()) {
                document.add(new Paragraph(c.getCertificationName(), normalFont));
                document.add(new Paragraph(c.getIssuingOrganization(), normalFont));
                document.add(new Paragraph(" "));
            }

        } catch (DocumentException e) {
            throw new RuntimeException("Error generating PDF", e);
        } finally {
            if (document.isOpen()) {
                document.close();
            }
        }

        return new ByteArrayInputStream(out.toByteArray());
    }
}
