package com.aijobportal.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PageController {

    @GetMapping("/")
    public String home() {
        return "index";
    }

    @GetMapping("/register")
    public String register() {
        return "register";
    }

    @GetMapping("/login")
    public String login() {
        return "login";
    }

    @GetMapping("/role-selection")
    public String roleSelection() {
        return "role-selection";
    }

    @GetMapping("/student-dashboard")
    public String studentDashboard() {
        return "student-dashboard";
    }

    @GetMapping("/recruiter-dashboard")
    public String recruiterDashboard() {
        return "recruiter-dashboard";
    }

    @GetMapping("/admin-dashboard")
    public String adminDashboard() {
        return "admin-dashboard";
    }

    @GetMapping("/profile")
    public String profile() {
        return "profile";
    }

    @GetMapping("/jobs-page")
    public String jobsPage() {
        return "jobs";
    }

    @GetMapping("/applications-page")
    public String applicationsPage() {
        return "applications";
    }
    @GetMapping("/recruiter-jobs")
    public String recruiterJobs() {
        return "recruiter-jobs";
    }

    @GetMapping("/recruiter-candidates-page")
    public String recruiterCandidatesPage() {
        return "recruiter-candidates";
    }

    @GetMapping("/shortlisted-candidates")
    public String shortlistedCandidates() {
        return "shortlisted-candidates";
    }

    @GetMapping("/offer-generator")
    public String offerGenerator() {
        return "offer-generator";
    }
    @GetMapping("/admin-users")
    public String adminUsers() {
        return "admin-users";
    }

    @GetMapping("/admin-jobs")
    public String adminJobs() {
        return "admin-jobs";
    }

    @GetMapping("/admin-analytics")
    public String adminAnalytics() {
        return "admin-analytics";
    }
    @GetMapping("/ai-score-page")
    public String aiScorePage() {
        return "ai-score";
    }
    @GetMapping("/post-job")
    public String postJob() {
        return "post-job";
    }
    @GetMapping("/student-post")
    public String studentPost() {
        return "student-post";
    }

    @GetMapping("/my-posts")
    public String myPosts() {
        return "my-posts";
    }
}