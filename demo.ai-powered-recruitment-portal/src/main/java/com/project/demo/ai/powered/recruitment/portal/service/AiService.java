package com.project.demo.ai.powered.recruitment.portal.service;

import java.util.Map;

public interface AiService {
	 Map<String, Object> analyzeResume(String resumeText, String jobDescription) throws Exception;
}
