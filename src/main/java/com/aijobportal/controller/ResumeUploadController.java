package com.aijobportal.controller;

import java.io.IOException;
import java.nio.file.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import com.aijobportal.service.StudentProfileService;

@RestController
@RequestMapping("/resume")
public class ResumeUploadController {

    @Value("${file.upload-dir}")
    private String uploadDir;

    @Autowired
    private StudentProfileService profileService;

    @PostMapping("/upload/{studentId}")
    public String uploadResume(@PathVariable Long studentId,
                               @RequestParam("file") MultipartFile file) {

        try {
            if (file.isEmpty()) {
                return "Please select a resume file.";
            }

            String originalFileName = file.getOriginalFilename();

            if (originalFileName == null || !originalFileName.toLowerCase().endsWith(".pdf")) {
                return "Only PDF resume files are allowed.";
            }

            Path uploadPath = Paths.get(uploadDir);

            if (!Files.exists(uploadPath)) {
                Files.createDirectories(uploadPath);
            }

            String safeName = originalFileName.replaceAll("\\s+", "_");
            String fileName = "student_" + studentId + "_" + System.currentTimeMillis() + "_" + safeName;

            Path filePath = uploadPath.resolve(fileName);
            Files.copy(file.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);

            profileService.updateResume(studentId, fileName);

            return "Resume uploaded successfully: " + fileName;

        } catch (IOException e) {
            return "Resume upload failed: " + e.getMessage();
        }
    }

    @GetMapping("/download/{fileName}")
    public ResponseEntity<Resource> downloadResume(@PathVariable String fileName) {

        try {
            Path filePath = Paths.get(uploadDir).resolve(fileName).normalize();
            Resource resource = new UrlResource(filePath.toUri());

            if (!resource.exists()) {
                return ResponseEntity.notFound().build();
            }

            return ResponseEntity.ok()
                    .contentType(MediaType.APPLICATION_PDF)
                    .header(HttpHeaders.CONTENT_DISPOSITION,
                            "attachment; filename=\"" + resource.getFilename() + "\"")
                    .body(resource);

        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }
}