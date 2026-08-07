package com.examly.springapp.service;

import com.examly.springapp.model.Template;

import java.util.List;
import java.util.Optional;

public interface TemplateService {

    Template saveTemplate(Template template);

    List<Template> getAllTemplates();

    Optional<Template> getTemplateById(Long id);

    Template updateTemplate(Long id, Template template);

    void deleteTemplate(Long id);

    List<Template> getTemplatesByCategory(String category);

    List<Template> getPremiumTemplates();

    List<String> getTemplateCategories();
}