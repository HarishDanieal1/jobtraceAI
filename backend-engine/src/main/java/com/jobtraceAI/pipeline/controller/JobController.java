package com.jobtraceAI.pipeline.controller;

import com.jobtraceAI.pipeline.domain.JobApplication;
import com.jobtraceAI.pipeline.repository.JobApplicationRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/jobs")
public class JobController {

    private final JobApplicationRepository repository;

    public JobController(JobApplicationRepository repository) {
        this.repository = repository;
    }

    // CREATE: Adds a new tracked job to your personal vault
    @PostMapping
    public ResponseEntity<JobApplication> addJob(
            @RequestBody JobApplication application, 
            @AuthenticationPrincipal Jwt jwt) {
        
        // Extract your unique ID from the secure security passport (JWT)
        UUID currentUserId = UUID.fromString(jwt.getSubject());
        application.setUserId(currentUserId);
        
        return ResponseEntity.ok(repository.save(application));
    }

    // READ: Lists all the applications you have saved
    @GetMapping
    public ResponseEntity<List<JobApplication>> getMyJobs(@AuthenticationPrincipal Jwt jwt) {
        UUID currentUserId = UUID.fromString(jwt.getSubject());
        return ResponseEntity.ok(repository.findByUserId(currentUserId));
    }
}