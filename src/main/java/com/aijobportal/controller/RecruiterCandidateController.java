package com.aijobportal.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.aijobportal.dto.CandidateDTO;
import com.aijobportal.service.RecruiterCandidateService;

@RestController
@RequestMapping("/recruiter")
public class RecruiterCandidateController {

    @Autowired
    private RecruiterCandidateService service;

    @GetMapping("/candidates")
    public List<CandidateDTO> candidates(){

        return service.getCandidates();

    }
    @GetMapping("/shortlist/{studentId}")
    public String shortlist(@PathVariable Long studentId){

        return "Student ID " + studentId + " shortlisted successfully.";

    }

    @GetMapping("/reject/{studentId}")
    public String reject(@PathVariable Long studentId){

        return "Student ID " + studentId + " rejected.";

    }
}