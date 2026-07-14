package com.examly.springapp.service.impl;

import com.examly.springapp.model.Certification;
import com.examly.springapp.repository.CertificationRepository;
import com.examly.springapp.service.CertificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CertificationServiceImpl implements CertificationService {

    @Autowired
    private CertificationRepository certificationRepository;

    @Override
    public Certification saveCertification(Certification certification) {
        return certificationRepository.save(certification);
    }

    @Override
    public List<Certification> getAllCertifications() {
        return certificationRepository.findAll();
    }

    @Override
    public Optional<Certification> getCertificationById(Long id) {
        return certificationRepository.findById(id);
    }

    @Override
    public Certification updateCertification(Long id, Certification certification) {
        certification.setId(id);
        return certificationRepository.save(certification);
    }

    @Override
    public void deleteCertification(Long id) {
        certificationRepository.deleteById(id);
    }
}