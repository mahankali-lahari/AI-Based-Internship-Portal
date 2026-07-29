package com.aijobportal.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.aijobportal.entity.StudentProfile;
import com.aijobportal.service.StudentProfileService;

@RestController
@RequestMapping("/student/profile")
public class StudentProfileController {

    @Autowired
    private StudentProfileService service;

    @PostMapping("/save")
    public String saveProfile(@RequestBody StudentProfile profile) {
        return service.saveProfile(profile);
    }

    @GetMapping("/{studentId}")
    public StudentProfile getProfile(@PathVariable Long studentId) {
        return service.getProfile(studentId);
    }
}