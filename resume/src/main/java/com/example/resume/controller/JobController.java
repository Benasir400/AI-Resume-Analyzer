package com.example.resume.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/jobs")
@CrossOrigin("*")
public class JobController {

    @GetMapping("/recommend")
    public List<String> recommendJobs(
            @RequestParam List<String> skills) {

        List<String> jobs =
                new ArrayList<>();

        if (skills.contains("java")) {

            jobs.add(
                    "Java Developer"
            );
        }

        if (skills.contains("spring boot")) {

            jobs.add(
                    "Backend Developer"
            );
        }

        if (skills.contains("react")) {

            jobs.add(
                    "Frontend Developer"
            );
        }

        if (skills.contains("mysql")) {

            jobs.add(
                    "Database Developer"
            );
        }

        if (
                skills.contains("java")
                &&
                skills.contains("react")
        ) {

            jobs.add(
                    "Full Stack Developer"
            );
        }

        return jobs;
    }
}