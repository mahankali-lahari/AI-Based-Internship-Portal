package com.aijobportal.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.aijobportal.entity.JobApplication;
import com.aijobportal.repository.JobApplicationRepository;

@Service
public class JobApplicationService {

    @Autowired
    private JobApplicationRepository repository;

    public JobApplication apply(JobApplication application) {
        application.setStatus("PENDING");
        return repository.save(application);
    }

    public List<JobApplication> getAllApplications() {
        return repository.findAll();
    }

    public List<JobApplication> getStudentApplications(Long studentId) {
        return repository.findByStudentId(studentId);
    }

    public List<JobApplication> getJobApplicants(Long jobId) {
        return repository.findByJobId(jobId);
    }

    public String updateStatus(Long id, String status) {
        JobApplication application = repository.findById(id).orElse(null);

        if (application == null) {
            return "Application not found";
        }

        application.setStatus(status.toUpperCase());
        repository.save(application);

        return "Application status updated to " + status.toUpperCase();
    }
}