package com.project.demo.ai.powered.recruitment.portal.service;

import java.util.Collections;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.project.demo.ai.powered.recruitment.portal.entity.Job;

@Service
public class MatchingService {
	
	/**
     * Matches candidate data against a job requirement.
     *
     * @param aiResult Parsed resume info (skills, experience_years, etc.)
     * @param job      Job entity with required skills and min experience
     * @return "Eligible" if candidate matches, otherwise "Not Eligible"
     */
    public String matchCandidate(Map<String, Object> aiResult, Job job) {
        // Extract candidate skills safely
        List<String> candidateSkills = (List<String>) aiResult.getOrDefault("skills", Collections.emptyList());

        // Extract experience safely
        int candidateExp = 0;
        Object expObj = aiResult.get("experience_years");
        if (expObj instanceof Integer) {
            candidateExp = (int) expObj;
        } else if (expObj instanceof String) {
            try {
                candidateExp = Integer.parseInt((String) expObj);
            } catch (NumberFormatException ignored) {
                candidateExp = 0;
            }
        }

        // Match experience
        boolean expOk = candidateExp >= job.getMinExperience();

        // Match skills
        boolean skillsOk = candidateSkills.containsAll(job.getRequiredSkills());

        // Final result
        return (expOk && skillsOk) ? "Eligible" : "Not Eligible";
    }
}
