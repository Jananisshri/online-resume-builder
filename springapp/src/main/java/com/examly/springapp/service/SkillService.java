package com.examly.springapp.service;

import com.examly.springapp.model.Skill;

import java.util.List;
import java.util.Optional;

public interface SkillService {

    Skill saveSkill(Skill skill);

    List<Skill> getAllSkills();

    Optional<Skill> getSkillById(Long id);

    Skill updateSkill(Long id, Skill skill);

    void deleteSkill(Long id);
}