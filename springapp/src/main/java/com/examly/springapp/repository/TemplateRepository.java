package com.examly.springapp.repository;

import com.examly.springapp.model.Template;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface TemplateRepository extends JpaRepository<Template, Long> {

    List<Template> findByCategoryIgnoreCase(String category);

    List<Template> findByPremiumTrue();

    @Query("SELECT DISTINCT t.category FROM Template t WHERE t.category IS NOT NULL")
    List<String> findDistinctCategories();
}