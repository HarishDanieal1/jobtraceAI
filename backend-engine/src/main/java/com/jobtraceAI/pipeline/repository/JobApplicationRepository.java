package com.jobtraceAI.pipeline.repository;

import com.jobtraceAI.pipeline.domain.JobApplication;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface JobApplicationRepository extends JpaRepository<JobApplication, UUID> {
    
    // Finds all jobs belonging to you specifically
    List<JobApplication> findByUserId(UUID userId);
    
    // Secure read-only lookups for friends using the random token
    Optional<JobApplication> findByShareToken(UUID shareToken);
}