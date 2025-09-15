package com.project.demo.ai.powered.recruitment.portal.service;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.UUID;

import org.apache.tika.Tika;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ResumeServiceImpl implements ResumeService {

    @Value("${app.resume.dir:./resumes}")
    private String resumeDir;

    private final Tika tika = new Tika();

    @Override
    public String saveResume(MultipartFile file) throws IOException {
        // ✅ Step 1: Get original filename
        String original = file.getOriginalFilename();

        // ✅ Step 2: Clean filename (replace spaces, quotes, etc.)
        String clean = (original == null) 
                ? "resume.pdf" 
                : original.replaceAll("[^A-Za-z0-9._-]", "_");

        // ✅ Step 3: Add UUID to make it unique
        String fileName = UUID.randomUUID() + "-" + clean;

        // ✅ Step 4: Build target path
        Path target = Paths.get(resumeDir).resolve(fileName);

        // ✅ Step 5: Save file
        Files.copy(file.getInputStream(), target, StandardCopyOption.REPLACE_EXISTING);

        // ✅ Step 6: Return only clean filename (not full path)
        return fileName;
    }

    // ✅ Helper: resolve stored resume path
    public Path resolveResumePath(String fileName) {
        return Paths.get(resumeDir).resolve(fileName);
    }

    @Override
    public String extractText(Path resumePath) throws Exception {
        try (InputStream is = Files.newInputStream(resumePath)) {
            return tika.parseToString(is);
        }
    }
}
