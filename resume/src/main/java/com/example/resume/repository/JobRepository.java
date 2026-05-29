package com.example.resume.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.resume.entity.Job;

public interface JobRepository extends JpaRepository<Job, Long> {

}