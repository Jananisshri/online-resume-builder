package com.examly.springapp.service;

import com.examly.springapp.model.Education;

import java.util.List;
import java.util.Optional;

public interface EducationService {

    Education saveEducation(Education education);

    List<Education> getAllEducations();

    Optional<Education> getEducationById(Long id);

    Education updateEducation(Long id, Education education);

    void deleteEducation(Long id);
}