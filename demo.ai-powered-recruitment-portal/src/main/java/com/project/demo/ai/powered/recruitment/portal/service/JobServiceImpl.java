package com.project.demo.ai.powered.recruitment.portal.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.project.demo.ai.powered.recruitment.portal.dto.JobDto;
import com.project.demo.ai.powered.recruitment.portal.entity.Job;
import com.project.demo.ai.powered.recruitment.portal.repository.JobRepository;

import lombok.RequiredArgsConstructor;


@Service
@RequiredArgsConstructor
@Transactional
public class JobServiceImpl implements JobService{
	 private final JobRepository jobRepository;

	    @Override
	    public JobDto createJob(JobDto dto) {
	        Job job = Job.builder()
	                .title(dto.getTitle())
	                .description(dto.getDescription())
	                .minExperience(dto.getMinExperience())
	                .requiredSkills(dto.getRequiredSkills())
	                .build();
	        Job saved = jobRepository.save(job);
	        return toDto(saved);
	    }

	    @Override
	    public JobDto getJob(Long id) {
	        return jobRepository.findById(id).map(this::toDto)
	                .orElseThrow(() -> new RuntimeException("Job not found: " + id));
	    }

	    @Override
	    public List<JobDto> listJobs() {
	        return jobRepository.findAll().stream().map(this::toDto).collect(Collectors.toList());
	    }

	    private JobDto toDto(Job j) {
	        return JobDto.builder()
	                .id(j.getId())
	                .title(j.getTitle())
	                .description(j.getDescription())
	                .minExperience(j.getMinExperience())
	                .requiredSkills(j.getRequiredSkills())
	                .build();
	    }
}
