package com.examly.springapp.controller;

import com.examly.springapp.model.Skill;
import com.examly.springapp.service.SkillService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "*")
public class SkillController {

    @Autowired
    private SkillService skillService;

    @GetMapping("/api/skills")
    public ResponseEntity<List<Skill>> getAllSkills() {
        return ResponseEntity.ok(skillService.getAllSkills());
    }

    @PostMapping("/api/resumes/{resumeId}/skills")
    public ResponseEntity<Skill> addSkill(
            @PathVariable Long resumeId,
            @Valid @RequestBody Skill skill,
            Authentication authentication) {

        return ResponseEntity.ok(
                skillService.addSkill(resumeId, skill, authentication.getName()));
    }

    @GetMapping("/api/resumes/{resumeId}/skills")
    public ResponseEntity<List<Skill>> getSkills(
            @PathVariable Long resumeId,
            Authentication authentication) {

        return ResponseEntity.ok(
                skillService.getSkills(resumeId, authentication.getName()));
    }

    @GetMapping("/api/resumes/{resumeId}/skills/{skillId}")
    public ResponseEntity<Skill> getSkill(
            @PathVariable Long resumeId,
            @PathVariable Long skillId,
            Authentication authentication) {

        return ResponseEntity.ok(
                skillService.getSkill(resumeId, skillId, authentication.getName()));
    }

    @PutMapping("/api/resumes/{resumeId}/skills/{skillId}")
    public ResponseEntity<Skill> updateSkill(
            @PathVariable Long resumeId,
            @PathVariable Long skillId,
            @Valid @RequestBody Skill skill,
            Authentication authentication) {

        return ResponseEntity.ok(
                skillService.updateSkill(resumeId, skillId, skill, authentication.getName()));
    }

    @DeleteMapping("/api/resumes/{resumeId}/skills/{skillId}")
    public ResponseEntity<String> deleteSkill(
            @PathVariable Long resumeId,
            @PathVariable Long skillId,
            Authentication authentication) {

        skillService.deleteSkill(resumeId, skillId, authentication.getName());
        return ResponseEntity.ok("Skill deleted successfully");
    }
}
