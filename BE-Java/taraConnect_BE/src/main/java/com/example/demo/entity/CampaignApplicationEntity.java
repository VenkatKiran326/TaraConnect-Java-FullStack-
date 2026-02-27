package com.example.demo.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;


@Entity
@Table(name = "campaign_applications")
public class CampaignApplicationEntity {

	//	Influencer Apply to Campaign
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long campaignId;      // which campaign

    private String influencerEmail;  // who applied

    private String status;  // APPLIED / APPROVED / REJECTED

    // Getters & Setters
    public Long getId() { return id; }

    public void setId(Long id) { this.id = id; }

    public Long getCampaignId() { return campaignId; }

    public void setCampaignId(Long campaignId) { this.campaignId = campaignId; }

    public String getInfluencerEmail() { return influencerEmail; }

    public void setInfluencerEmail(String influencerEmail) {
        this.influencerEmail = influencerEmail;
    }

    public String getStatus() { return status; }

    public void setStatus(String status) { this.status = status; }
}
