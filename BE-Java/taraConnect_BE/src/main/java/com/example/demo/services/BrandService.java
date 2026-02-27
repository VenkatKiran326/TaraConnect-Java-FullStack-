package com.example.demo.services;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.dto.CampaignResponseDTO;
import com.example.demo.entity.CampaignApplicationEntity;
import com.example.demo.entity.CampaignEntity;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.exception.UnauthorizedException;
import com.example.demo.repository.CampaignApplicationRepository;
import com.example.demo.repository.CampaignRepository;

@Service
public class BrandService {

    @Autowired
    private CampaignRepository campaignRepository;

    @Autowired
    private CampaignApplicationRepository applicationRepository;

    public void createCampaign(CampaignEntity campaign, String brandEmail) {
        campaign.setStatus("ACTIVE");
        campaign.setBrandEmail(brandEmail);
        campaignRepository.save(campaign);
    }

    public List<CampaignResponseDTO> getBrandCampaigns(String email) {

        List<CampaignEntity> campaigns = campaignRepository.findByBrandEmail(email);

        return campaigns.stream()
                .map(c -> new CampaignResponseDTO(
                        c.getId(),
                        c.getTitle(),
                        c.getDescription(),
                        c.getBudget(),
                        c.getStatus()
                ))
                .toList();
    }


    public List<CampaignApplicationEntity> getApplicants(Long campaignId) {
        return applicationRepository.findByCampaignId(campaignId);
    }

    public void approveApplication(Long id, String brandEmail) {
        CampaignApplicationEntity application =
                applicationRepository.findById(id)
                        .orElseThrow(() ->  new ResourceNotFoundException("Application Not Found"));

        CampaignEntity campaign =
                campaignRepository.findById(application.getCampaignId())
                        .orElseThrow(() ->  new ResourceNotFoundException("Campaign Not Found"));

        if (!campaign.getBrandEmail().equals(brandEmail)) {
        	throw new UnauthorizedException("You are not allowed to perform this action");

        }

        application.setStatus("APPROVED");
        applicationRepository.save(application);
    }

    public void rejectApplication(Long id, String brandEmail) {
        CampaignApplicationEntity application =
                applicationRepository.findById(id)
                        .orElseThrow(() -> new RuntimeException("Application Not Found"));

        CampaignEntity campaign =
                campaignRepository.findById(application.getCampaignId())
                        .orElseThrow(() -> new RuntimeException("Campaign Not Found"));

        if (!campaign.getBrandEmail().equals(brandEmail)) {
        	throw new UnauthorizedException("You are not allowed to perform this action");

        }

        application.setStatus("REJECTED");
        applicationRepository.save(application);
    }

    public void closeCampaign(Long id, String brandEmail) {
        CampaignEntity campaign =
                campaignRepository.findById(id)
                        .orElseThrow(() -> new RuntimeException("Campaign Not Found"));

        if (!campaign.getBrandEmail().equals(brandEmail)) {
        	throw new UnauthorizedException("You are not allowed to perform this action");

        }

        campaign.setStatus("CLOSED");
        campaignRepository.save(campaign);
    }

    public void deleteCampaign(Long id, String brandEmail) {
        CampaignEntity campaign =
                campaignRepository.findById(id)
                        .orElseThrow(() -> new RuntimeException("Campaign Not Found"));

        if (!campaign.getBrandEmail().equals(brandEmail)) {
        	throw new UnauthorizedException("You are not allowed to perform this action");

        }

        campaignRepository.delete(campaign);
    }

    public Map<String, Long> getDashboard(String brandEmail) {

    	// 1️⃣ Get all campaigns of this brand
        List<CampaignEntity> campaigns =
                campaignRepository.findByBrandEmail(brandEmail);

        List<Long> campaignIds = campaigns.stream()
                .map(CampaignEntity::getId)
                .toList();

        long totalCampaigns = campaigns.size();

        long activeCampaigns =
                campaignRepository.countByBrandEmailAndStatus(brandEmail, "ACTIVE");

        long totalApplications = 0;
        long approved = 0;
        long rejected = 0;

        if (!campaignIds.isEmpty()) {
            totalApplications =
                    applicationRepository.countByCampaignIdIn(campaignIds);

            approved =
                    applicationRepository.countByCampaignIdInAndStatus(campaignIds, "APPROVED");

            rejected =
                    applicationRepository.countByCampaignIdInAndStatus(campaignIds, "REJECTED");
        }

        Map<String, Long> dashboard = new HashMap<>();

        dashboard.put("Total Campaigns", totalCampaigns);
        dashboard.put("Active Campaigns", activeCampaigns);
        dashboard.put("Total Applications", totalApplications);
        dashboard.put("Approved", approved);
        dashboard.put("Rejected", rejected);

        return dashboard;
    }
}
