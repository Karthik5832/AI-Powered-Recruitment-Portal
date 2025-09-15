package com.project.demo.ai.powered.recruitment.portal.service;

import java.util.List;

import com.project.demo.ai.powered.recruitment.portal.dto.JobDto;

public interface JobService {
	 JobDto createJob(JobDto dto);
	 JobDto getJob(Long id);
	 List<JobDto> listJobs();
}
