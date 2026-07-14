package com.examly.springapp.controller;

import com.examly.springapp.model.Certification;
import com.examly.springapp.service.CertificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/certifications")
@CrossOrigin(origins = "*")
public class CertificationController {

    @Autowired
    private CertificationService certificationService;

    @PostMapping
    public Certification createCertification(@RequestBody Certification certification) {
        return certificationService.saveCertification(certification);
    }

    @GetMapping
    public List<Certification> getAllCertifications() {
        return certificationService.getAllCertifications();
    }

    @GetMapping("/{id}")
    public Optional<Certification> getCertificationById(@PathVariable Long id) {
        return certificationService.getCertificationById(id);
    }

    @PutMapping("/{id}")
    public Certification updateCertification(@PathVariable Long id,
                                             @RequestBody Certification certification) {
        return certificationService.updateCertification(id, certification);
    }

    @DeleteMapping("/{id}")
    public String deleteCertification(@PathVariable Long id) {
        certificationService.deleteCertification(id);
        return "Certification deleted successfully";
    }
}