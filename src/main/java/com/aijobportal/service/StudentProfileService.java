package com.aijobportal.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.aijobportal.entity.StudentProfile;
import com.aijobportal.repository.StudentProfileRepository;

@Service
public class StudentProfileService {

    @Autowired
    private StudentProfileRepository repository;

    public String saveProfile(StudentProfile profile) {

        if (profile.getAadhaarNumber() == null || !profile.getAadhaarNumber().matches("\\d{12}")) {
            return "Aadhaar number must be exactly 12 digits.";
        }

        if (profile.getPanNumber() != null && !profile.getPanNumber().isBlank()) {
            if (!profile.getPanNumber().matches("[A-Z]{5}[0-9]{4}[A-Z]{1}")) {
                return "Invalid PAN format.";
            }
        }

        StudentProfile existing = repository.findByStudentId(profile.getStudentId());

        if (existing != null) {
            existing.setAddress(profile.getAddress());
            existing.setState(profile.getState());
            existing.setCountry(profile.getCountry());
            existing.setAadhaarNumber(profile.getAadhaarNumber());
            existing.setPanNumber(profile.getPanNumber());
            existing.setEducation(profile.getEducation());
            existing.setSkills(profile.getSkills());
            existing.setDescription(profile.getDescription());

            if (profile.getResumeFile() != null) {
                existing.setResumeFile(profile.getResumeFile());
            }

            repository.save(existing);
            return "Student profile updated successfully.";
        }

        repository.save(profile);
        return "Student profile saved successfully.";
    }

    public StudentProfile getProfile(Long studentId) {
        return repository.findByStudentId(studentId);
    }

    public StudentProfile updateResume(Long studentId, String resumeFileName) {
        StudentProfile profile = repository.findByStudentId(studentId);

        if (profile == null) {
            profile = new StudentProfile();
            profile.setStudentId(studentId);
        }

        profile.setResumeFile(resumeFileName);
        return repository.save(profile);
    }
}