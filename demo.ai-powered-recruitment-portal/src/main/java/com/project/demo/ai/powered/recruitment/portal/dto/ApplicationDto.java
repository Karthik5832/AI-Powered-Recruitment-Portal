package com.project.demo.ai.powered.recruitment.portal.dto;

import lombok.*;

import java.time.Instant;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class ApplicationDto {
    private Long id;
    private Long jobId;
    private Long candidateId;
    private String resumePath;
    private Double aiScore;
    private Integer candidateExperienceYears;
    private Instant appliedAt;
    private String eligibility;
}
