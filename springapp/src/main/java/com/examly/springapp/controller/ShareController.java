package com.examly.springapp.controller;

import com.examly.springapp.dto.ResumePreviewDTO;
import com.examly.springapp.service.ResumePreviewService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/share")
@CrossOrigin(origins = "*")
public class ShareController {

    @Autowired
    private ResumePreviewService resumePreviewService;

    @GetMapping("/{token}")
    public ResponseEntity<ResumePreviewDTO> getSharedResume(@PathVariable String token) {
        return ResponseEntity.ok(resumePreviewService.getSharedResumePreview(token));
    }
}
