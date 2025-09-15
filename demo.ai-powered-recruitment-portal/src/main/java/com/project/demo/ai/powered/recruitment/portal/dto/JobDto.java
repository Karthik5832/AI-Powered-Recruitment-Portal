package com.project.demo.ai.powered.recruitment.portal.dto;

import lombok.*;

import java.util.List;
import java.util.Set;


@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class JobDto {
    private Long id;
    private String title;
    private String description;
    private Integer minExperience;
    private List<String> requiredSkills;
}
