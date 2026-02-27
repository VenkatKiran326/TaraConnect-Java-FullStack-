package com.example.demo.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.CampaignApplicationEntity;
import com.example.demo.entity.CampaignEntity;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.repository.CampaignApplicationRepository;
import com.example.demo.repository.CampaignRepository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.PageRequest;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.data.domain.Sort;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/user")
public class UserController {
	
	@Autowired
    private CampaignRepository campaignRepository;
	
// used to View Active Campaigns this controller
    // @GetMapping("/campaigns")
    // public List<CampaignEntity> viewActiveCampaigns() {
    //    return campaignRepository.findByStatus("ACTIVE");
    // }
    
//    @GetMapping("/active-campaigns")
//    public List<CampaignEntity> getActiveCampaigns() {
//        return campaignRepository.findByStatus("ACTIVE");
//    }
   //this code replace above code
    @GetMapping("/active-campaigns")
    public Page<CampaignEntity> getActiveCampaigns(
    		 @RequestParam(defaultValue = "0") int page,
    	        @RequestParam(defaultValue = "5") int size,
    	        @RequestParam(defaultValue = "0") double minBudget,
    	        @RequestParam(defaultValue = "1000000") double maxBudget,
    	        @RequestParam(required = false) String search,
    	        @RequestParam(defaultValue = "id") String sortBy,
    	        @RequestParam(defaultValue = "asc") String direction) {

    	    Sort sort = direction.equalsIgnoreCase("desc") ?
    	            Sort.by(sortBy).descending() :
    	            Sort.by(sortBy).ascending();

    	    Pageable pageable = PageRequest.of(page, size, sort);

    	    if (search != null && !search.isEmpty()) {
    	        return campaignRepository
    	                .findByStatusAndTitleContainingIgnoreCase(
    	                        "ACTIVE", search, pageable);
    	    }

    	    return campaignRepository
    	            .findByStatusAndBudgetBetween(
    	                    "ACTIVE", minBudget, maxBudget, pageable);
    	}
    
    @Autowired
    private CampaignApplicationRepository applicationRepository;
    
    @PostMapping("/apply/{campaignId}")
    public String applyToCampaign(@PathVariable Long campaignId,
                                  org.springframework.security.core.Authentication authentication) {

    	CampaignEntity campaign = campaignRepository
                .findById(campaignId)
                .orElseThrow(() -> new ResourceNotFoundException("Campaign Not Found"));

        //  Only allow ACTIVE campaigns
        if(!campaign.getStatus().equals("ACTIVE")) {
            return "Campaign is not active!";
        }
    	
    		//  Check duplicate first
        if(applicationRepository.existsByCampaignIdAndInfluencerEmail(
                campaignId, authentication.getName())) {
            return "You already applied to this campaign!"; 
        }

        CampaignApplicationEntity application = new CampaignApplicationEntity();
        application.setCampaignId(campaignId);
        application.setInfluencerEmail(authentication.getName());
        application.setStatus("APPLIED");
        applicationRepository.save(application);
        return "Applied Successfully ✅";
    }

    
    @GetMapping("/dashboard")
    public Map<String, Long> influencerDashboard(
            org.springframework.security.core.Authentication authentication) {

        String email = authentication.getName();

        long total = applicationRepository.countByInfluencerEmail(email);
        long approved = applicationRepository
                .countByInfluencerEmailAndStatus(email, "APPROVED");
        long rejected = applicationRepository
                .countByInfluencerEmailAndStatus(email, "REJECTED");
        long pending = applicationRepository
                .countByInfluencerEmailAndStatus(email, "APPLIED");

        Map<String, Long> dashboard = new HashMap<>();

        dashboard.put("Total Applications", total);
        dashboard.put("Approved", approved);
        dashboard.put("Rejected", rejected);
        dashboard.put("Pending", pending);

        return dashboard;
    }
}


