package com.aijobportal.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.aijobportal.entity.JobApplication;

public interface JobApplicationRepository extends JpaRepository<JobApplication, Long> {
    List<JobApplication> findByStudentId(Long studentId);
    List<JobApplication> findByJobId(Long jobId);
}