package com.project.demo.ai.powered.recruitment.portal.dto;

import lombok.*;
import org.springframework.web.multipart.MultipartFile;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class ApplyRequest {
	
    private Long candidateId;
    private MultipartFile file;
}
