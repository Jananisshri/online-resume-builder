package com.examly.springapp.service;

import com.examly.springapp.model.Certification;

import java.util.List;
import java.util.Optional;

public interface CertificationService {

    Certification saveCertification(Certification certification);

    List<Certification> getAllCertifications();

    Optional<Certification> getCertificationById(Long id);

    Certification updateCertification(Long id, Certification certification);

    void deleteCertification(Long id);
}