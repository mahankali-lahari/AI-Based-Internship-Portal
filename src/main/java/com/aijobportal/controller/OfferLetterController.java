package com.aijobportal.controller;

import java.time.LocalDate;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.aijobportal.entity.User;
import com.aijobportal.repository.UserRepository;

@RestController
@RequestMapping("/offer")
public class OfferLetterController {

    @Autowired
    private UserRepository userRepository;

    @GetMapping("/{studentId}")
    public String generateOfferLetter(
            @PathVariable Long studentId,
            @RequestParam(required = false) String name,
            @RequestParam(defaultValue = "/recruiter/dashboard") String back) {

        String candidateName = name != null && !name.isBlank() ? name : "Candidate " + studentId;

        Optional<User> userOpt = userRepository.findById(studentId);
        if ((name == null || name.isBlank()) && userOpt.isPresent()
                && userOpt.get().getFullName() != null
                && !userOpt.get().getFullName().isBlank()) {
            candidateName = userOpt.get().getFullName();
        }

        return """
        <html>
        <body style='font-family:Arial;background:#eef2f7;padding:40px;'>
        <div style='background:white;max-width:850px;margin:auto;padding:40px;border-radius:12px;box-shadow:0 0 15px #999;'>
        <h1 style='text-align:center;color:#0d6efd;'>AI JOB PORTAL</h1>
        <h2 style='text-align:center;'>OFFER LETTER</h2>
        <hr>
        <p><b>Date:</b> %s</p>
        <p>Dear <b>%s</b>,</p>
        <p>Congratulations!</p>
        <p>We are pleased to offer you the position of <b>Java Full Stack Developer</b> at <b>AI Based Internship & Job Portal Pvt. Ltd.</b></p>
        <p>Your resume profile, skills and AI-based analysis score were reviewed successfully.</p>
        <p><b>Package:</b> ₹6,00,000 per annum</p>
        <p><b>Joining Date:</b> 15-07-2026</p>
        <p>We welcome you to our organization and wish you a successful career.</p>
        <br>
        <p>Regards,<br><b>HR Team</b><br>AI Based Internship & Job Portal</p>
        <br>
        <button onclick='window.print()' style='padding:10px 25px;background:#198754;color:white;border:none;border-radius:6px;'>Download / Save as PDF</button>
        <a href='%s' style='padding:11px 25px;background:#0d6efd;color:white;text-decoration:none;border-radius:6px;margin-left:10px;'>Back</a>
        </div>
        </body>
        </html>
        """.formatted(LocalDate.now(), candidateName, back);
    }
}