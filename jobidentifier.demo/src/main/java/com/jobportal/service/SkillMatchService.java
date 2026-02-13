package com.jobportal.service;

import com.jobportal.dto.SkillGapResponse;
import com.jobportal.model.Job;
import com.jobportal.repository.JobRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class SkillMatchService {

    private final JobRepository jobRepository;
    private final ResumeParserService resumeParserService;

    public SkillMatchService(
            JobRepository jobRepository,
            ResumeParserService resumeParserService
    ) {
        this.jobRepository = jobRepository;
        this.resumeParserService = resumeParserService;
    }

    public SkillGapResponse analyze(Long jobId, MultipartFile file) {

        Job job = jobRepository.findById(jobId)
                .orElseThrow(() -> new RuntimeException("Job not found"));

        List<String> resumeSkills =
                resumeParserService.extractSkills(file);

        List<String> jobSkills = Arrays.stream(job.getDescription().split(","))
                .map(String::trim)
                .map(String::toUpperCase)
                .collect(Collectors.toList());

        Set<String> resumeSet = new HashSet<>(resumeSkills);
        Set<String> jobSet = new HashSet<>(jobSkills);

        Set<String> matched = new HashSet<>(resumeSet);
        matched.retainAll(jobSet);

        Set<String> missing = new HashSet<>(jobSet);
        missing.removeAll(resumeSet);

        int matchPercentage = jobSet.isEmpty()
                ? 0
                : (int) ((matched.size() * 100.0) / jobSet.size());

        return new SkillGapResponse(
                matchPercentage,
                matched,
                missing
        );
    }
}
