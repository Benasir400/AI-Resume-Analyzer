package com.example.resume.controller;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.pdfbox.Loader;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import com.example.resume.service.ResumeService;

@RestController
@RequestMapping("/api/resume")
@CrossOrigin("*")
public class ResumeController {

    @Autowired
    private ResumeService resumeService;

    @PostMapping("/upload")
    public ResponseEntity<?> uploadResume(
            @RequestParam("file")
            MultipartFile file) {

        try {

            if (file.isEmpty()) {

                return ResponseEntity
                        .badRequest()
                        .body("Please upload file");
            }

            // Upload folder
            String uploadDir =
                    System.getProperty("user.dir")
                    + File.separator
                    + "uploads";

            File folder = new File(uploadDir);

            if (!folder.exists()) {

                folder.mkdirs();
            }

            // File name
            String fileName =
                    file.getOriginalFilename();

            // Save file
            Path filePath =
                    Paths.get(uploadDir, fileName);

            Files.write(
                    filePath,
                    file.getBytes()
            );

            // Read PDF
            PDDocument document =
                    Loader.loadPDF(
                            filePath.toFile()
                    );

            PDFTextStripper pdfStripper =
                    new PDFTextStripper();

            String text =
                    pdfStripper.getText(document);

            document.close();

            // Extract Skills
            List<String> skills =
                    resumeService.extractSkills(text);

            // ATS Score
            int score =
                    resumeService
                    .calculateATSScore(skills);

            // Suggestions
            List<String> suggestions =
                    resumeService
                    .getSuggestions(skills);

            // Save Database
            resumeService.saveResume(
                    fileName,
                    skills,
                    score
            );

            // Response
            Map<String, Object> response =
                    new HashMap<>();

            response.put(
                    "fileName",
                    fileName
            );

            response.put(
                    "skills",
                    skills
            );

            response.put(
                    "atsScore",
                    score
            );

            response.put(
                    "suggestions",
                    suggestions
            );

            return ResponseEntity.ok(response);

        } catch (Exception e) {

            e.printStackTrace();

            return ResponseEntity
                    .badRequest()
                    .body(
                            "Backend Error: "
                            + e.getMessage()
                    );
        }
    }
}