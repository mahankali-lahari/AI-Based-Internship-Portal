package com.aijobportal.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.aijobportal.dto.CandidateDTO;
import com.aijobportal.entity.ResumeAnalysis;
import com.aijobportal.entity.StudentProfile;
import com.aijobportal.entity.User;
import com.aijobportal.repository.UserRepository;

@Service
public class RecruiterCandidateService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private StudentProfileService profileService;

    @Autowired
    private AIService aiService;

    public List<CandidateDTO> getCandidates(){

        List<CandidateDTO> list=new ArrayList<>();

        List<User> users=userRepository.findAll();

        for(User user:users){

            if(user.getRole().toString().equals("STUDENT")){

                StudentProfile profile=profileService.getProfile(user.getId());

                CandidateDTO dto=new CandidateDTO();

                dto.setStudentId(user.getId());
                dto.setStudentName(user.getFullName());
                dto.setEmail(user.getEmail());

                if(profile!=null){

                    dto.setEducation(profile.getEducation());
                    dto.setSkills(profile.getSkills());
                    dto.setResumeFile(profile.getResumeFile());

                    ResumeAnalysis ai=aiService.analyze(profile);

                    dto.setResumeScore(ai.getResumeScore());
                    dto.setAtsScore(ai.getAtsScore());
                    dto.setSuggestion(ai.getSuggestion());

                }

                list.add(dto);

            }

        }

        return list;

    }

}