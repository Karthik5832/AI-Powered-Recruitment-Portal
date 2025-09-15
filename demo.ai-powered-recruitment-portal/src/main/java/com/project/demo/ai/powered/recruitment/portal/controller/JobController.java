package com.project.demo.ai.powered.recruitment.portal.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.project.demo.ai.powered.recruitment.portal.dto.JobDto;
import com.project.demo.ai.powered.recruitment.portal.service.JobService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/jobs")
@RequiredArgsConstructor
public class JobController {	
	
	private final JobService jobService;

	@PostMapping
	public ResponseEntity<JobDto> create(@RequestBody JobDto dto) {
	    JobDto savedJob = jobService.createJob(dto);
	    return ResponseEntity.status(HttpStatus.CREATED).body(savedJob); // 201 CREATED
	}
	
    @GetMapping("/{id}")
    public ResponseEntity<JobDto> get(@PathVariable Long id) {
        return ResponseEntity.ok(jobService.getJob(id));
    }

    @GetMapping
    public ResponseEntity<List<JobDto>> list() {
        return ResponseEntity.ok(jobService.listJobs());
    }
}
