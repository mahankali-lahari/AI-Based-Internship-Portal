package com.aijobportal.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.aijobportal.repository.JobApplicationRepository;
import com.aijobportal.repository.JobRepository;
import com.aijobportal.repository.UserRepository;

@RestController
@RequestMapping("/admin/stats")
public class AdminStatsController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private JobRepository jobRepository;

    @Autowired
    private JobApplicationRepository applicationRepository;

    @GetMapping
    public Map<String, Long> stats() {
        Map<String, Long> data = new HashMap<>();

        data.put("totalUsers", userRepository.count());
        data.put("totalJobs", jobRepository.count());
        data.put("totalApplications", applicationRepository.count());

        return data;
    }
}