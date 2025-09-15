package com.project.demo.ai.powered.recruitment.portal.service;

import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import com.project.demo.ai.powered.recruitment.portal.dto.ApplicationDto;

public interface ApplicationService {
	ApplicationDto applyToJob(Long jobId, Long candidateId, MultipartFile file) throws Exception;
	  List<ApplicationDto> getUserApplications(Long candidateId);
	  List<ApplicationDto> getJobApplications(Long jobId);
	  
	    // ✅ New
	    List<ApplicationDto> getAllApplications();
	    ApplicationDto updateApplicationStatus(Long id, String status);
}

