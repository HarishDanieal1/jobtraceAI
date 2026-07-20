package com.jobtraceAI.pipeline.controller;

import com.jobtraceAI.pipeline.domain.JobApplication;
import com.jobtraceAI.pipeline.domain.SearchFilter;
import com.jobtraceAI.pipeline.repository.JobApplicationRepository;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/v1/jobs")
public class JobSearchController {

    private final JobApplicationRepository repository;

    public JobSearchController(JobApplicationRepository repository) {
        this.repository = repository;
    }

    // Listens generically for matching paths, then verifies the strict custom verb condition
    @RequestMapping(value = "/search", method = { RequestMethod.POST, RequestMethod.GET })
    public ResponseEntity<?> searchJobs(
            @RequestBody SearchFilter filter,
            HttpServletRequest request,
            @AuthenticationPrincipal Jwt jwt) {
        
        // RFC 10008 requires an explicit Content-Type validation check
        if (request.getHeader("Content-Type") == null) {
            return ResponseEntity.status(HttpStatus.UNSUPPORTED_MEDIA_TYPE)
                    .body("RFC 10008 Error: Content-Type header is mandatory for QUERY requests.");
        }

        UUID currentUserId = UUID.fromString(jwt.getSubject());
        
        // Fetch all jobs belonging to the logged-in user
        List<JobApplication> filteredJobs = repository.findByUserId(currentUserId).stream()
            .filter(job -> filter.getCompanyName() == null || 
                    job.getCompanyName().toLowerCase().contains(filter.getCompanyName().toLowerCase()))
            .filter(job -> filter.getStatus() == null || 
                    job.getStatus().equalsIgnoreCase(filter.getStatus()))
            .collect(Collectors.collectingAndThen(Collectors.toList(), ResponseEntity::ok)).getBody();

        return ResponseEntity.ok(filteredJobs);
    }
}