package com.project.demo.ai.powered.recruitment.portal.service;

import java.nio.file.Path;

import org.springframework.web.multipart.MultipartFile;
 	
public interface ResumeService {
	String saveResume(MultipartFile file) throws Exception;
    String extractText(Path resumePath) throws Exception;
    // ✅ Add this so ApplicationServiceImpl can call it
    Path resolveResumePath(String fileName);
}
