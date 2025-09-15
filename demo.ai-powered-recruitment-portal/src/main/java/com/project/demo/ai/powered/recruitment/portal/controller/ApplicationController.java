package com.project.demo.ai.powered.recruitment.portal.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.core.io.UrlResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;


import com.project.demo.ai.powered.recruitment.portal.dto.ApplicationDto;
import com.project.demo.ai.powered.recruitment.portal.repository.ApplicationRepository;
import com.project.demo.ai.powered.recruitment.portal.service.ApplicationService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/applications")
@RequiredArgsConstructor
public class ApplicationController {
	
	private final ApplicationService applicationService;
	private final ApplicationRepository applicationRepository;


    // Candidate applies for a job
    @PostMapping("/{jobId}/apply/{candidateId}")
    public ResponseEntity<ApplicationDto> applyToJob(
            @PathVariable Long jobId,
            @PathVariable Long candidateId,
            @RequestParam("file") MultipartFile file) throws Exception {
        return ResponseEntity.ok(applicationService.applyToJob(jobId, candidateId, file));
    }

    // Candidate dashboard: view own applications
    @GetMapping("/users/{candidateId}/applications")
    public ResponseEntity<List<ApplicationDto>> getUserApplications(@PathVariable Long candidateId) {
        return ResponseEntity.ok(applicationService.getUserApplications(candidateId));
    }

    // Recruiter dashboard: view all applicants for a job
    @GetMapping("/jobs/{jobId}/applications")
    public ResponseEntity<List<ApplicationDto>> getJobApplications(@PathVariable Long jobId) {
        return ResponseEntity.ok(applicationService.getJobApplications(jobId));
    }
    
    // ✅ HR: view ALL applications (not only by job/candidate)
    @GetMapping
    public ResponseEntity<List<ApplicationDto>> getAllApplications() {
        return ResponseEntity.ok(applicationService.getAllApplications());
    }

    // ✅ HR: Accept application
    @PutMapping("/{id}/accept")
    public ResponseEntity<ApplicationDto> acceptApplication(@PathVariable Long id) {
        return ResponseEntity.ok(applicationService.updateApplicationStatus(id, "Accepted"));
    }

    // ✅ HR: Reject application
    @PutMapping("/{id}/reject")
    public ResponseEntity<ApplicationDto> rejectApplication(@PathVariable Long id) {
        return ResponseEntity.ok(applicationService.updateApplicationStatus(id, "Rejected"));
    }
    
    @Value("${app.resume.dir}")
    private String resumeDir;

    @GetMapping("/resumes/{filename}")
    public ResponseEntity<Resource> getResume(@PathVariable String filename) throws IOException {
        Path filePath = Paths.get(resumeDir).resolve(filename);

        if (!Files.exists(filePath)) {
            return ResponseEntity.notFound().build();
        }

        Resource file = new UrlResource(filePath.toUri());

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "inline; filename=\"" + filename + "\"")
                .contentType(MediaType.APPLICATION_PDF)
                .body(file);
    }






    
    
 // Helper method → Entity → DTO conversion
    private ApplicationDto toDto(com.project.demo.ai.powered.recruitment.portal.entity.ApplicationEntity app) { // Changed type from Application to ApplicationEntity
        return ApplicationDto.builder()
            .id(app.getId())
            .jobId(app.getJob().getId())
            .candidateId(app.getCandidate().getId())
            .resumePath(app.getResumePath())
            .aiScore(app.getAiScore())
            .candidateExperienceYears(app.getCandidateExperienceYears()) // Correctly use candidateExperienceYears from ApplicationEntity
            .eligibility(app.getEligibility()) 
            .appliedAt(app.getAppliedAt())
            .build();
    }
 
}   
    
    
    
    
    
    
    
    
    
    
    
    
    

