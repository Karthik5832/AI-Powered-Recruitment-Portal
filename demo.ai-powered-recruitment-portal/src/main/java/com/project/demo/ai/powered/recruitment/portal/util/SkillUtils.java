package com.project.demo.ai.powered.recruitment.portal.util;

import java.util.Set;
import java.util.stream.Collectors;

public class SkillUtils {
	public static Set<String> normalize(Set<String> skills) {
        return skills.stream()
                .map(s -> s.trim().toLowerCase())
                .collect(Collectors.toSet());
    }
}
