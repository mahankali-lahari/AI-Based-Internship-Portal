package com.aijobportal.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.aijobportal.entity.JobApplication;
import com.aijobportal.service.JobApplicationService;

@RestController
@RequestMapping("/applications")
public class JobApplicationController {

    @Autowired
    private JobApplicationService service;

    @PostMapping("/apply")
    public JobApplication apply(@RequestBody JobApplication application) {
        return service.apply(application);
    }

    @GetMapping("/all")
    public List<JobApplication> allApplications() {
        return service.getAllApplications();
    }

    @GetMapping("/student/{studentId}")
    public List<JobApplication> studentApplications(@PathVariable Long studentId) {
        return service.getStudentApplications(studentId);
    }

    @GetMapping("/job/{jobId}")
    public List<JobApplication> jobApplicants(@PathVariable Long jobId) {
        return service.getJobApplicants(jobId);
    }

    @PutMapping("/status/{id}")
    public String updateStatus(@PathVariable Long id, @RequestParam String status) {
        return service.updateStatus(id, status);
    }
}