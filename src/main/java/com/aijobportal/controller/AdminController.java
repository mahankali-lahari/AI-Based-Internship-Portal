package com.aijobportal.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.aijobportal.entity.Job;
import com.aijobportal.entity.User;
import com.aijobportal.repository.JobApplicationRepository;
import com.aijobportal.repository.JobRepository;
import com.aijobportal.repository.UserRepository;

@RestController
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private JobRepository jobRepository;

    @Autowired
    private JobApplicationRepository applicationRepository;

    // ==============================
    // ADMIN DASHBOARD
    // ==============================
    @GetMapping("/dashboard")
    public Map<String, Object> dashboard() {

        Map<String, Object> dashboard = new HashMap<>();

        long students = 0;
        long recruiters = 0;
        long admins = 0;

        for (User user : userRepository.findAll()) {

            if (user.getRole().toString().equalsIgnoreCase("STUDENT")) {
                students++;
            } else if (user.getRole().toString().equalsIgnoreCase("RECRUITER")) {
                recruiters++;
            } else if (user.getRole().toString().equalsIgnoreCase("ADMIN")) {
                admins++;
            }
        }

        dashboard.put("Total Users", userRepository.count());
        dashboard.put("Total Students", students);
        dashboard.put("Total Recruiters", recruiters);
        dashboard.put("Total Admins", admins);
        dashboard.put("Total Jobs", jobRepository.count());
        dashboard.put("Total Applications", applicationRepository.count());

        return dashboard;
    }

    // ==============================
    // VIEW ALL USERS
    // ==============================
    @GetMapping("/users")
    public Iterable<User> getUsers() {
        return userRepository.findAll();
    }

    // ==============================
    // VIEW ALL JOBS
    // ==============================
    @GetMapping("/jobs")
    public Iterable<Job> getJobs() {
        return jobRepository.findAll();
    }

    // ==============================
    // DELETE JOB
    // ==============================
    @DeleteMapping("/deleteJob/{id}")
    public String deleteJob(@PathVariable Long id) {

        if (!jobRepository.existsById(id)) {
            return "Job not found.";
        }

        jobRepository.deleteById(id);

        return "Job deleted successfully.";
    }

    // ==============================
    // SIMPLE FAKE JOB DETECTOR
    // ==============================
    @PostMapping("/fake-job/analyze")
    public String analyzeJob(@RequestBody Job job) {

        String salary = job.getSalary() == null ? "" : job.getSalary().toLowerCase();
        String description = job.getDescription() == null ? "" : job.getDescription().toLowerCase();
        String company = job.getCompanyName() == null ? "" : job.getCompanyName().toLowerCase();

        if (company.isBlank()
                || company.contains("unknown")
                || company.contains("fake")
                || company.contains("no company")) {
            return "⚠ Fake Job Detected: Company profile is not authorized.";
        }

        if (description.length() < 25) {
            return "⚠ Fake Job Detected: Job description is too short.";
        }

        if (salary.contains("50 lpa")
                || salary.contains("100 lpa")
                || salary.contains("1 crore")
                || salary.contains("earn money")
                || salary.contains("unlimited")) {
            return "⚠ Fake Job Detected: Unrealistic salary found.";
        }

        if (description.contains("registration fee")
                || description.contains("pay first")
                || description.contains("deposit")
                || description.contains("processing fee")) {
            return "⚠ Fake Job Detected: Payment request found.";
        }

        return "✅ Genuine Job Post";
    }

}