package com.aijobportal.service;

import org.springframework.stereotype.Service;

import com.aijobportal.entity.ResumeAnalysis;
import com.aijobportal.entity.StudentProfile;

@Service
public class AIService {

    public ResumeAnalysis analyze(StudentProfile profile){

        ResumeAnalysis result = new ResumeAnalysis();

        int score = 50;

        if(profile.getSkills()!=null && !profile.getSkills().isBlank())
            score += 15;

        if(profile.getEducation()!=null && !profile.getEducation().isBlank())
            score += 10;

        if(profile.getResumeFile()!=null && !profile.getResumeFile().isBlank())
            score += 15;

        if(profile.getDescription()!=null && !profile.getDescription().isBlank())
            score += 10;

        result.setResumeScore(score);
        result.setAtsScore(score-5);
        result.setSkillGap(100-score);

        if(score>=85)
            result.setSuggestion("Excellent Resume. Ready to Apply.");

        else if(score>=70)
            result.setSuggestion("Good Resume. Add Certifications and Projects.");

        else
            result.setSuggestion("Improve Skills, Resume and Description.");

        return result;
    }

}