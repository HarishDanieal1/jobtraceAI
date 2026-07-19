package com.jobtraceAI.pipeline.domain;

import jakarta.persistence.*;
import java.time.ZonedDateTime;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "job_applications", schema = "public")
public class JobApplication {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID id;

    @Column(name = "user_id", nullable = false)
    private UUID userId;

    @Column(name = "company_name", nullable = false)
    private String companyName;

    @Column(name = "job_title", nullable = false)
    private String jobTitle;

    private String location;

    // Stores keywords as a dynamic list of text elements
    @ElementCollection
    @CollectionTable(name = "job_keywords", joinColumns = @JoinColumn(name = "application_id"))
    @Column(name = "keyword")
    private List<String> keywords;

    @Column(name = "job_url", nullable = false)
    private String jobUrl;

    @Column(name = "date_submitted")
    private ZonedDateTime dateSubmitted = ZonedDateTime.now();

    private String status = "Scraped";

    @Column(name = "share_token", unique = true)
    private UUID shareToken = UUID.randomUUID();

    // Getters and Setters
    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }
    public UUID getUserId() { return userId; }
    public void setUserId(UUID userId) { this.userId = userId; }
    public String getCompanyName() { return companyName; }
    public void setCompanyName(String companyName) { this.companyName = companyName; }
    public String getJobTitle() { return jobTitle; }
    public void setJobTitle(String jobTitle) { this.jobTitle = jobTitle; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public UUID getShareToken() { return shareToken; }
}