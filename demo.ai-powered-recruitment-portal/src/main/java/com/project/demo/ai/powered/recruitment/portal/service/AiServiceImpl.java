package com.project.demo.ai.powered.recruitment.portal.service;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AiServiceImpl implements AiService{
		
	 @Value("${app.ai.apiKey:}")
	    private String apiKey;

	    @Value("${app.ai.url:https://api.openai.com/v1/chat/completions}")
	    private String aiUrl;

	    private final ObjectMapper mapper = new ObjectMapper();
	    private final HttpClient client = HttpClient.newHttpClient();

	    @Override
	    public Map<String, Object> analyzeResume(String resumeText, String jobDescription) throws Exception {
	        // Prompt
	        String prompt = "Extract the candidate skills and estimate experience years. "
	                + "Return JSON only with keys: skills (array of strings) and experience_years (number).\n\n"
	                + "JobDescription: " + jobDescription + "\n\nResume:\n" + resumeText;

	        Map<String, Object> body = Map.of(
	                "model", "gpt-4o-mini",
	                "messages", java.util.List.of(Map.of("role", "user", "content", prompt)),
	                "temperature", 0.0);

	        String requestBody = mapper.writeValueAsString(body);

	        HttpRequest req = HttpRequest.newBuilder()
	                .uri(URI.create(aiUrl))
	                .header("Authorization", "Bearer " + apiKey)
	                .header("Content-Type", "application/json")
	                .POST(HttpRequest.BodyPublishers.ofString(requestBody))
	                .build();

	        HttpResponse<String> resp = client.send(req, HttpResponse.BodyHandlers.ofString());

	        // 🔍 Debug log
	        System.out.println("AI raw response: " + resp.body());

	        // Parse safely
	        JsonNode root = mapper.readTree(resp.body());
	        JsonNode choices = root.path("choices");

	        if (!choices.isArray() || choices.size() == 0) {
	            throw new RuntimeException("AI response invalid: " + resp.body());
	        }

	        JsonNode contentNode = choices.get(0).path("message").path("content");
	        if (contentNode.isMissingNode() || contentNode.asText().isEmpty()) {
	            throw new RuntimeException("AI response missing content: " + resp.body());
	        }

	        String content = contentNode.asText();

	        // Sometimes AI wraps JSON in markdown (```json ... ```), strip it
	        if (content.startsWith("```")) {
	            content = content.replaceAll("```json", "")
	                             .replaceAll("```", "")
	                             .trim();
	        }

	        // Parse final JSON
	        try {
	            return mapper.readValue(content, new TypeReference<Map<String, Object>>() {});
	        } catch (Exception e) {
	            Map<String, Object> fallback = new HashMap<>();
	            fallback.put("skills", java.util.List.of());
	            fallback.put("experience_years", 0);
	            return fallback;
	        }
	    }
}
