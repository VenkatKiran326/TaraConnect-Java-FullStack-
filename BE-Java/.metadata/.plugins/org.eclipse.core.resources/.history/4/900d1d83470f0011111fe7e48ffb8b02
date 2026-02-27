package com.example.demo.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.security.core.Authentication;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.demo.dto.CampaignResponseDTO;
import com.example.demo.entity.CampaignApplicationEntity;
import com.example.demo.entity.CampaignEntity;
import com.example.demo.services.BrandService;

@RestController
@RequestMapping("/brand")
public class BrandController {

    @Autowired
    private BrandService brandService;

    // 🔹 Create Campaign
    @PostMapping("/campaign")
    public ResponseEntity<Map<String, String>> createCampaign(
            @RequestBody CampaignEntity campaign,
            Authentication authentication) {

        brandService.createCampaign(campaign, authentication.getName());

        Map<String, String> response = new HashMap<>();
        response.put("message", "Campaign Created Successfully 🚀");

        return ResponseEntity.status(201).body(response);
    }

    // 🔹 View My Campaigns
    @GetMapping("/campaigns")
    public ResponseEntity<List<CampaignResponseDTO>> getMyCampaigns(
            Authentication authentication) {

        return ResponseEntity.ok(
                brandService.getBrandCampaigns(authentication.getName()));
    }



    // 🔹 View Applicants
    @GetMapping("/applicants/{campaignId}")
    public ResponseEntity<List<CampaignApplicationEntity>> viewApplicants(
            @PathVariable Long campaignId) {

        return ResponseEntity.ok(
                brandService.getApplicants(campaignId));
    }

    // 🔹 Approve Application
    @PutMapping("/application/{id}/approve")
    public ResponseEntity<Map<String, String>> approveApplication(
            @PathVariable Long id,
            Authentication authentication) {

        brandService.approveApplication(id, authentication.getName());

        Map<String, String> response = new HashMap<>();
        response.put("message", "Application Approved ✅");

        return ResponseEntity.ok(response);
    }

    // 🔹 Reject Application
    @PutMapping("/application/{id}/reject")
    public ResponseEntity<Map<String, String>> rejectApplication(
            @PathVariable Long id,
            Authentication authentication) {

        brandService.rejectApplication(id, authentication.getName());

        Map<String, String> response = new HashMap<>();
        response.put("message", "Application Rejected ❌");

        return ResponseEntity.ok(response);
    }

    // 🔹 Close Campaign
    @PutMapping("/campaign/{id}/close")
    public ResponseEntity<Map<String, String>> closeCampaign(
            @PathVariable Long id,
            Authentication authentication) {

        brandService.closeCampaign(id, authentication.getName());

        Map<String, String> response = new HashMap<>();
        response.put("message", "Campaign Closed Successfully 🔒");

        return ResponseEntity.ok(response);
    }

    // 🔹 Delete Campaign
    @DeleteMapping("/campaign/{id}")
    public ResponseEntity<Map<String, String>> deleteCampaign(
            @PathVariable Long id,
            Authentication authentication) {

        brandService.deleteCampaign(id, authentication.getName());

        Map<String, String> response = new HashMap<>();
        response.put("message", "Campaign Deleted Successfully");

        return ResponseEntity.ok(response);
    }

    // 🔹 Dashboard
    @GetMapping("/dashboard")
    public ResponseEntity<Map<String, Long>> getBrandDashboard(
            Authentication authentication) {

        return ResponseEntity.ok(
                brandService.getDashboard(authentication.getName()));
    }
}
