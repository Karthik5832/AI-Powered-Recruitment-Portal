package com.project.demo.ai.powered.recruitment.portal.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;


@Entity
@Table(name = "applications")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class ApplicationEntity {
	
	 @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;

	    @ManyToOne(optional = false)
	    private Job job;

	    @ManyToOne(optional = false)
	    private User candidate;

	    private String resumePath; // filesystem or S3 path

	    private Double aiScore;

	    private Integer candidateExperienceYears;

	    private Instant appliedAt;
	    
	    @Column(name = "eligibility")
	    private String eligibility; // "Eligible" or "Not Eligible"
	    
	    @Column(nullable = false)
	    private String status = "Pending";
}
