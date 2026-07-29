package com.aijobportal.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.aijobportal.entity.ResumeAnalysis;
import com.aijobportal.entity.StudentProfile;
import com.aijobportal.service.AIService;
import com.aijobportal.service.StudentProfileService;

@RestController
@RequestMapping("/ai")
public class AIController {

    @Autowired
    private AIService aiService;

    @Autowired
    private StudentProfileService profileService;

    @GetMapping("/resume/{studentId}")
    public ResumeAnalysis analyze(@PathVariable Long studentId){

        StudentProfile profile = profileService.getProfile(studentId);

        return aiService.analyze(profile);

    }

}