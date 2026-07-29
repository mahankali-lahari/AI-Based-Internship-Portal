package com.aijobportal.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/recruiter")
public class RecruiterController {

    @GetMapping("/dashboard")
    public String dashboard() {

        return "recruiter-dashboard";

    }

}