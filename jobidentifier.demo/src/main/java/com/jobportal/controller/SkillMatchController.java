package com.jobportal.controller;

import com.jobportal.dto.SkillGapResponse;
import com.jobportal.service.SkillMatchService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/match")
public class SkillMatchController {

    private final SkillMatchService matchService;

    public SkillMatchController(SkillMatchService matchService) {
        this.matchService = matchService;
    }

    @PostMapping("/{jobId}")
    public ResponseEntity<SkillGapResponse> matchSkills(
            @PathVariable Long jobId,
            @RequestParam("file") MultipartFile file
    ) {
        return ResponseEntity.ok(
                matchService.analyze(jobId, file)
        );
    }
}
