package com.aijobportal.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.aijobportal.entity.Job;

public interface JobRepository extends JpaRepository<Job, Long>{

}