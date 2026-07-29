package com.aijobportal.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.aijobportal.dto.AdminDashboardDTO;
import com.aijobportal.entity.User;
import com.aijobportal.repository.JobApplicationRepository;
import com.aijobportal.repository.JobRepository;
import com.aijobportal.repository.UserRepository;

@Service
public class AdminDashboardService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private JobRepository jobRepository;

    @Autowired
    private JobApplicationRepository applicationRepository;

    public AdminDashboardDTO dashboard() {

        AdminDashboardDTO dto = new AdminDashboardDTO();

        dto.setTotalUsers(userRepository.count());
        dto.setTotalJobs(jobRepository.count());
        dto.setTotalApplications(applicationRepository.count());

        long students = 0;
        long recruiters = 0;
        long admins = 0;

        for(User user : userRepository.findAll()) {

            if(user.getRole().toString().equals("STUDENT"))
                students++;

            else if(user.getRole().toString().equals("RECRUITER"))
                recruiters++;

            else if(user.getRole().toString().equals("ADMIN"))
                admins++;
        }

        dto.setTotalStudents(students);
        dto.setTotalRecruiters(recruiters);
        dto.setTotalAdmins(admins);

        return dto;
    }
}