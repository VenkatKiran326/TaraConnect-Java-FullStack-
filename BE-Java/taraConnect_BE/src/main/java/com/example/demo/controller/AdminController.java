package com.example.demo.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import com.example.demo.entity.CampaignApplicationEntity;
import com.example.demo.entity.CampaignEntity;
import com.example.demo.entity.RegisterEntity;
import com.example.demo.repository.CampaignApplicationRepository;
import com.example.demo.repository.CampaignRepository;
import com.example.demo.repository.RegisterRepository;

@RestController
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private RegisterRepository registerRepository;

    @Autowired
    private CampaignRepository campaignRepository;

    @Autowired
    private CampaignApplicationRepository applicationRepository;

    // 🔹 View All Users
    @GetMapping("/users")
    public ResponseEntity<List<RegisterEntity>> getAllUsers() {
        return ResponseEntity.ok(registerRepository.findAll());
    }

    // 🔹 View All Campaigns
    @GetMapping("/campaigns")
    public ResponseEntity<List<CampaignEntity>> getAllCampaigns() {
        return ResponseEntity.ok(campaignRepository.findAll());
    }

    // 🔹 View All Applications
    @GetMapping("/applications")
    public ResponseEntity<List<CampaignApplicationEntity>> getAllApplications() {
        return ResponseEntity.ok(applicationRepository.findAll());
    }

    // 🔹 Delete Any Campaign
    @DeleteMapping("/campaign/{id}")
    public ResponseEntity<Map<String, String>> deleteCampaign(@PathVariable Long id) {

        campaignRepository.deleteById(id);

        Map<String, String> response = new HashMap<>();
        response.put("message", "Campaign Deleted By Admin");

        return ResponseEntity.ok(response);
    }

    // 🔹 Delete Any User
    @DeleteMapping("/user/{id}")
    public ResponseEntity<Map<String, String>> deleteUser(@PathVariable Long id) {

        registerRepository.deleteById(id);

        Map<String, String> response = new HashMap<>();
        response.put("message", "User Deleted By Admin");

        return ResponseEntity.ok(response);
    }

    // 🔹 Platform Dashboard
    @GetMapping("/dashboard")
    public ResponseEntity<Map<String, Long>> getAdminDashboard() {

        long totalUsers = registerRepository.count();
        long totalCampaigns = campaignRepository.count();
        long totalApplications = applicationRepository.count();

        Map<String, Long> dashboard = new HashMap<>();

        dashboard.put("Total Users", totalUsers);
        dashboard.put("Total Campaigns", totalCampaigns);
        dashboard.put("Total Applications", totalApplications);

        return ResponseEntity.ok(dashboard);
    }
}