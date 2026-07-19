package com.jobtraceAI.sharing.controller;

import com.jobtraceAI.pipeline.domain.JobApplication;
import com.jobtraceAI.pipeline.repository.JobApplicationRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/shares")
public class ShareController {

    private final JobApplicationRepository repository;

    public ShareController(JobApplicationRepository repository) {
        this.repository = repository;
    }

    // Accessible without a login passport! Reads tracking status via share token.
    @GetMapping("/{token}")
    public ResponseEntity<JobApplication> getSharedApplication(@PathVariable UUID token) {
        Optional<JobApplication> app = repository.findByShareToken(token);
        
        return app.map(ResponseEntity::ok)
                  .orElseGet(() -> ResponseEntity.notFound().build());
    }
}