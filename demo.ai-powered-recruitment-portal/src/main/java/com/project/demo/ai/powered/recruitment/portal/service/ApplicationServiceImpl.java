package com.project.demo.ai.powered.recruitment.portal.service;

import java.nio.file.Path;
import java.time.Instant;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.project.demo.ai.powered.recruitment.portal.dto.ApplicationDto;
import com.project.demo.ai.powered.recruitment.portal.entity.ApplicationEntity;
import com.project.demo.ai.powered.recruitment.portal.entity.Job;
import com.project.demo.ai.powered.recruitment.portal.entity.User;
import com.project.demo.ai.powered.recruitment.portal.repository.ApplicationRepository;
import com.project.demo.ai.powered.recruitment.portal.repository.JobRepository;
import com.project.demo.ai.powered.recruitment.portal.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class ApplicationServiceImpl implements ApplicationService{
	private final JobRepository jobRepository;
    private final UserRepository userRepository;
    private final ApplicationRepository applicationRepository;
    private final ResumeService resumeService;
    private final AiService aiService;
    private final MatchingService matchingService;

    @Override
    public ApplicationDto applyToJob(Long jobId, Long candidateId, MultipartFile file) throws Exception {
        Job job = jobRepository.findById(jobId)
                .orElseThrow(() -> new RuntimeException("Job not found"));
        User candidate = userRepository.findById(candidateId)
                .orElseThrow(() -> new RuntimeException("Candidate not found"));

     // 1) Save resume and get only filename
        String fileName = resumeService.saveResume(file);
        String text = resumeService.extractText(resumeService.resolveResumePath(fileName));
        
       




        // 3) Call AI
        Map<String, Object> aiRes = aiService.analyzeResume(text, job.getDescription());
        System.out.println("AI response: " + aiRes);

        // 4) Parse skills
        List<String> skills = parseSkills(aiRes.get("skills"));

        // 5) Parse experience
        int expYears = parseExperience(aiRes.get("experience_years"));

        // 6) Compute score
        double score = computeScore(
                job.getRequiredSkills() == null ? List.of() : job.getRequiredSkills(),
                new HashSet<>(skills),
                job.getMinExperience() == null ? 0 : job.getMinExperience(),
                expYears
        );
        
        String eligibility;
        if (score >= 70) {
            eligibility = "Eligible for interview";
        } else {
            eligibility = "Not eligible";
        }

        // 7) Save application
        ApplicationEntity saved = applicationRepository.save(
                ApplicationEntity.builder()
                        .job(job)
                        .candidate(candidate)
                        .resumePath(fileName)
                        .aiScore(score)
                        .candidateExperienceYears(expYears)
                        .eligibility(eligibility)
                        .appliedAt(Instant.now())
                        .build()
        );

        // 8) Return DTO
        return toDto(saved);
    }

    @Transactional(readOnly = true)
    public List<ApplicationDto> getUserApplications(Long candidateId) {
        return applicationRepository.findByCandidateId(candidateId)
                .stream()
                .map(this::toDto)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<ApplicationDto> getJobApplications(Long jobId) {
        return applicationRepository.findByJobIdOrderByAiScoreDesc(jobId)
                .stream()
                .map(this::toDto)
                .toList();
    }

    // ---------- Helpers ----------

    private List<String> parseSkills(Object skillsObj) {
        if (skillsObj == null) {
            return List.of();
        }
        try {
            if (skillsObj instanceof List<?> list) {
                return list.stream()
                           .filter(Objects::nonNull)
                           .map(Object::toString)
                           .map(String::toLowerCase)
                           .collect(Collectors.toList());
            }
            if (skillsObj instanceof String s) {
                // Handle comma-separated skills
                return List.of(s.split(",")).stream()
                           .map(String::trim)
                           .map(String::toLowerCase)
                           .toList();
            }
        } catch (Exception e) {
            System.out.println("⚠️ Could not parse skills: " + skillsObj);
        }
        return List.of();
    }

    private int parseExperience(Object expObj) {
        if (expObj == null) return 0;
        try {
            String expStr = expObj.toString().replaceAll("[^0-9.]", "");
            if (expStr.isEmpty()) return 0;
            return (int) Math.round(Double.parseDouble(expStr));
        } catch (Exception e) {
            System.out.println("⚠️ Could not parse experience: " + expObj);
            return 0;
        	}
        }

    private double computeScore(List<String> jobSkills, Set<String> resumeSkills,
                                int jobMinExp, int candidateExpYears) {
        long matches = jobSkills.stream()
                .filter(js -> resumeSkills.stream().anyMatch(rs -> rs.equalsIgnoreCase(js)))
                .count();
        double skillScore = jobSkills.isEmpty() ? 0.0 : (matches / (double) jobSkills.size()) * 100.0;
        double expScore = jobMinExp <= 0 ? 100.0 : Math.min(100.0, (candidateExpYears / (double) jobMinExp) * 100.0);
        return (skillScore * 0.7) + (expScore * 0.3);
    }

    private ApplicationDto toDto(ApplicationEntity a) {
        return ApplicationDto.builder()
                .id(a.getId())
                .jobId(a.getJob().getId())
                .candidateId(a.getCandidate().getId())
                .resumePath(a.getResumePath())
                .aiScore(a.getAiScore())
                .candidateExperienceYears(a.getCandidateExperienceYears())
                .appliedAt(a.getAppliedAt())
                .eligibility(a.getEligibility())
                .build();
    }
    
    @Transactional(readOnly = true)
    public List<ApplicationDto> getAllApplications() {
        return applicationRepository.findAll()
                .stream()
                .map(this::toDto)
                .toList();
    }

    @Override
    public ApplicationDto updateApplicationStatus(Long id, String status) {
        ApplicationEntity app = applicationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Application not found"));

        // You should add a "status" column in ApplicationEntity if not already there
        app.setStatus(status);

        ApplicationEntity updated = applicationRepository.save(app);
        return toDto(updated);
    }
}
