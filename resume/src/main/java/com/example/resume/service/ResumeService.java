package com.example.resume.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.resume.entity.Resume;
import com.example.resume.repository.ResumeRepository;

@Service
public class ResumeService {

    @Autowired
    private ResumeRepository resumeRepository;

    // Extract Skills
    public List<String> extractSkills(String text) {

        String[] skillsArray = {
                "java",
                "spring",
                "spring boot",
                "react",
                "mysql",
                "html",
                "css",
                "javascript",
                "python",
                "sql",
                "mongodb"
        };

        List<String> foundSkills =
                new ArrayList<>();

        text = text.toLowerCase();

        for (String skill : skillsArray) {

            if (text.contains(skill)) {

                foundSkills.add(skill);
            }
        }

        return foundSkills;
    }

    // Smart ATS Score
    public int calculateATSScore(
        List<String> skills) {

    int score = 0;

    // Base skill scoring
    score += skills.size() * 6;

    // Important skills weightage
    if (skills.contains("java")) {
        score += 8;
    }

    if (skills.contains("spring boot")) {
        score += 10;
    }

    if (skills.contains("react")) {
        score += 10;
    }

    if (skills.contains("mysql")) {
        score += 6;
    }

    if (skills.contains("mongodb")) {
        score += 6;
    }

    if (skills.contains("javascript")) {
        score += 5;
    }

    if (skills.contains("html")) {
        score += 3;
    }

    if (skills.contains("css")) {
        score += 3;
    }

    // Full Stack bonus
    if (
            skills.contains("java")
            &&
            skills.contains("react")
            &&
            skills.contains("mysql")
    ) {

        score += 10;
    }

    // Real ATS limit
    if (score > 95) {
        score = 95;
    }

    // Minimum realistic score
    if (score < 25) {
        score += 20;
    }

    return score;
}
    // AI Suggestions
    public List<String> getSuggestions(
            List<String> skills) {

        List<String> suggestions =
                new ArrayList<>();

        if (!skills.contains("java")) {

            suggestions.add(
                    "Add Java skill"
            );
        }

        if (!skills.contains("react")) {

            suggestions.add(
                    "Add React projects"
            );
        }

        if (!skills.contains("spring boot")) {

            suggestions.add(
                    "Learn Spring Boot"
            );
        }

        if (!skills.contains("mysql")) {

            suggestions.add(
                    "Add Database knowledge"
            );
        }

        if (skills.size() < 5) {

            suggestions.add(
                    "Add more technical skills"
            );
        }

        return suggestions;
    }

    // Save Resume
    public Resume saveResume(
            String fileName,
            List<String> skills,
            int score) {

        Resume resume = new Resume();

        resume.setFileName(fileName);

        resume.setSkills(
                skills.toString()
        );

        resume.setAtsScore(score);

        return resumeRepository.save(resume);
    }

    // Get All Resumes
    public List<Resume> getAllResumes() {

        return resumeRepository.findAll();
    }
}