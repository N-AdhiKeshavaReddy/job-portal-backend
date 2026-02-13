package com.jobportal.controller;

import com.jobportal.model.Job;
import com.jobportal.service.JobService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/jobs")
public class JobController {

    private final JobService jobService;

    public JobController(JobService jobService) {
        this.jobService = jobService;
    }

    // ✅ ONLY EMPLOYER CAN CREATE JOB
    @PreAuthorize("hasRole('EMPLOYER')")
    @PostMapping
    public Job createJob(@RequestBody Job job) {
        return jobService.save(job);
    }

    // ✅ BOTH EMPLOYER & JOB_SEEKER CAN VIEW JOBS
    @PreAuthorize("hasAnyRole('EMPLOYER','JOB_SEEKER')")
    @GetMapping
    public List<Job> getAllJobs() {
        return jobService.findAll();
    }

    @PreAuthorize("hasAnyRole('EMPLOYER','JOB_SEEKER')")
    @GetMapping("/{id}")
    public Job getJobById(@PathVariable Long id) {
        return jobService.findById(id);
    }
}
