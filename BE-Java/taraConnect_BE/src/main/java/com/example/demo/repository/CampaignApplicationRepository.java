package com.example.demo.repository;
import java.util.List;
import java.util.Optional;

import com.example.demo.entity.CampaignApplicationEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CampaignApplicationRepository extends JpaRepository<CampaignApplicationEntity, Long> {

    List<CampaignApplicationEntity> findByInfluencerEmail(String email);

    List<CampaignApplicationEntity> findByCampaignId(Long campaignId);
    
    Optional<CampaignApplicationEntity> findById(Long id);

//    Duplicate Application Prevention
    boolean existsByCampaignIdAndInfluencerEmail(Long campaignId, String influencerEmail);

//    Dashboard API
    long countByCampaignId(Long campaignId);
    long countByInfluencerEmail(String influencerEmail);
    long countByInfluencerEmailAndStatus(String influencerEmail, String status);
    long countByStatus(String status);
    // 🔥 New methods for Brand Dashboard
    long countByCampaignIdIn(List<Long> campaignIds);

    long countByCampaignIdInAndStatus(List<Long> campaignIds, String status);

    
}
