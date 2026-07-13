package com.examly.springapp.controller;

import java.io.ByteArrayOutputStream;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.itextpdf.text.Document;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.PdfWriter;
import com.examly.springapp.model.Resume;
import com.examly.springapp.service.ResumeService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;




@RestController
@RequestMapping("/api/resumes")
public class ResumeController {
    
    @Autowired
    private ResumeService ser;

    @PostMapping
    public ResponseEntity<Resume> saveResume(@RequestBody Resume res) {
        Resume save = ser.saveResume(res);
        return ResponseEntity.ok(save);
    }
    
    @GetMapping
    public ResponseEntity<?> getAllResumes() {
        return ResponseEntity.ok(ser.getAllResumes());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getResume(@PathVariable Long id) {
        Resume resume = ser.getResume(id);
        if (resume == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(resume);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteResume(@PathVariable Long id) {
        Resume resume = ser.getResume(id);
        if(resume == null) {
            return ResponseEntity.notFound().build();
        }
        ser.deleteResume(id);
        return ResponseEntity.ok().build();
    }
    @GetMapping("/{id}/pdf")
    public ResponseEntity<byte[]> downloadResume(@PathVariable Long id) {
        Resume resume = ser.getResume(id);
        if (resume == null) {
            return ResponseEntity.notFound().build();
        }
        try {
            ByteArrayOutputStream output = new ByteArrayOutputStream();
            Document doc = new Document();
            PdfWriter.getInstance(doc, output);

            doc.open();

            doc.add(new Paragraph("Resume"));

            doc.add(new Paragraph(""));

            doc.add(new Paragraph("Full Name : " + resume.getFullName()));
            doc.add(new Paragraph("Email : " + resume.getEmail()));
            doc.add(new Paragraph("Phone : " + resume.getPhone()));

            doc.add(new Paragraph(""));
            doc.add(new Paragraph("Summary"));
            doc.add(new Paragraph(resume.getSummary()));

            doc.add(new Paragraph(""));
            doc.add(new Paragraph("Skills"));

            for (String skill : resume.getSkills()) {
                doc.add(new Paragraph("- " + skill));
            }

            doc.add(new Paragraph(""));
            doc.add(new Paragraph("Education"));

            for (String edu : resume.getEducation()) {
                doc.add(new Paragraph("- " + edu));
            }

            doc.add(new Paragraph(""));
            doc.add(new Paragraph("Experience"));

            for (String exp : resume.getExperience()) {
                doc.add(new Paragraph("- " + exp));
            }

            doc.close();

            HttpHeaders headers = new HttpHeaders();

            headers.setContentType(MediaType.APPLICATION_PDF);

            headers.setContentDispositionFormData("attachment", "resume.pdf");

            return new ResponseEntity<>(output.toByteArray(),
                    headers,
                    HttpStatus.OK);

        } catch (Exception e) {

            return ResponseEntity.internalServerError().build();

        }
    }
}
