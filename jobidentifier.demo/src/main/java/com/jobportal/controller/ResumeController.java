package com.jobportal.controller;

import com.jobportal.service.ResumeService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.Set;

@RestController
@RequestMapping("/api/resume")
public class ResumeController {

    private final ResumeService resumeService;

    public ResumeController(ResumeService resumeService) {
        this.resumeService = resumeService;
    }

    @PostMapping("/upload")
    public ResponseEntity<Set<String>> uploadResume(
            @RequestParam("file") MultipartFile file) throws Exception {

        return ResponseEntity.ok(resumeService.extractSkills(file));
    }
}
