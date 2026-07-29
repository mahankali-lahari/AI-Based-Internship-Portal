package com.aijobportal.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.aijobportal.entity.StudentProfile;

public interface StudentProfileRepository extends JpaRepository<StudentProfile, Long> {
    StudentProfile findByStudentId(Long studentId);
}