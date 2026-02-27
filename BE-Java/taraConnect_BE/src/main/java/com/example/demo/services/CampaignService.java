package com.example.demo.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.CampaignEntity;
import com.example.demo.repository.CampaignRepository;

@Service
public class CampaignService {

    @Autowired
    private CampaignRepository campaignRepository;

    public CampaignEntity createCampaign(CampaignEntity campaign, String brandEmail) {
        campaign.setStatus("ACTIVE");
        campaign.setBrandEmail(brandEmail);
        return campaignRepository.save(campaign);
    }

    public List<CampaignEntity> getBrandCampaigns(String brandEmail) {
        return campaignRepository.findByBrandEmail(brandEmail);
    }

    public CampaignEntity closeCampaign(Long id, String brandEmail) {

        CampaignEntity campaign = campaignRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Campaign not found"));

        if (!campaign.getBrandEmail().equals(brandEmail)) {
            throw new RuntimeException("Unauthorized!");
        }

        campaign.setStatus("CLOSED");

        return campaignRepository.save(campaign);
    }
}
