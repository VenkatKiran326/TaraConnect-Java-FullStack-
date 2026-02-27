package com.example.demo.repository;

import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.entity.CampaignEntity;

public interface CampaignRepository extends JpaRepository<CampaignEntity, Long>{
	
	List<CampaignEntity> findByBrandEmail(String brandEmail);
	
//    List<CampaignEntity> findByStatus(String status);  this line replaced with below line

Page<CampaignEntity> findByStatus(String status, Pageable pageable);
	
// Dashboard API
    long countByBrandEmail(String brandEmail);
    long countByBrandEmailAndStatus(String brandEmail, String status);

    
//    sorting and filter
    Page<CampaignEntity> findByStatusAndBudgetBetween(
            String status,
            double minBudget,
            double maxBudget,
            Pageable pageable);

    Page<CampaignEntity> findByStatusAndTitleContainingIgnoreCase(
            String status,
            String keyword,
            Pageable pageable);
    
}
