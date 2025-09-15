package com.project.demo.ai.powered.recruitment.portal.repository;

import java.util.List;


import org.springframework.data.jpa.repository.JpaRepository;
import com.project.demo.ai.powered.recruitment.portal.entity.ApplicationEntity;

public interface ApplicationRepository extends JpaRepository<ApplicationEntity, Long>{
	
	List<ApplicationEntity> findByCandidateId(Long candidateId);
	List<ApplicationEntity> findByJobIdOrderByAiScoreDesc(Long jobId);
}
