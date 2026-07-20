package com.jobtraceAI.pipeline.domain;

// This object represents the search options sent inside the request body
public class SearchFilter {
    private String companyName;
    private String status;

    // Getters and Setters
    public String getCompanyName() { return companyName; }
    public void setCompanyName(String companyName) { this.companyName = companyName; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}