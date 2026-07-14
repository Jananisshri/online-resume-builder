package com.examly.springapp.service;

import com.examly.springapp.model.Experience;

import java.util.List;
import java.util.Optional;

public interface ExperienceService {

    Experience saveExperience(Experience experience);

    List<Experience> getAllExperiences();

    Optional<Experience> getExperienceById(Long id);

    Experience updateExperience(Long id, Experience experience);

    void deleteExperience(Long id);
}