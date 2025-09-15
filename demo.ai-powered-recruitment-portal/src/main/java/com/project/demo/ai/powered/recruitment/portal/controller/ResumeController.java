package com.project.demo.ai.powered.recruitment.portal.controller;

import java.nio.file.Path;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.project.demo.ai.powered.recruitment.portal.dto.JobDto;
import com.project.demo.ai.powered.recruitment.portal.service.AiService;
import com.project.demo.ai.powered.recruitment.portal.service.ResumeService;


import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("resumes")
@RequiredArgsConstructor
public class ResumeController {
	private final ResumeService resumeService;
    private final AiService aiService;

    @PostMapping("/upload/{jobId}")
    public ResponseEntity<Map<String,Object>> uploadResume(
            @RequestParam("file") MultipartFile file,
            @PathVariable Long jobId) throws Exception {

        // 1. Save resume
        String filePath = resumeService.saveResume(file);

        // 2. Extract text
        String text = resumeService.extractText(Path.of(filePath));

        // (Fetch JobDto by jobId from JobService — you already have JobService)
        JobDto job = JobDto.builder()
                .title("Java Developer") // (demo, replace with jobService.getJob(jobId))
                .description("Java + Spring Boot + MySQL required")
                .minExperience(2)
                .requiredSkills((List<String>) Set.of("Java","Spring Boot","MySQL"))
                .build();

        // 3. Call AI
        Map<String,Object> analysis = aiService.analyzeResume(text, job.getDescription());

        return ResponseEntity.ok(analysis);
    }
}
