
package com.rc.jobassistant.controller;

import java.util.List;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.rc.jobassistant.model.Application;
import com.rc.jobassistant.service.ApplicationService;

@RestController
@RequestMapping("/api/applications")
public class ApplicationController {

    private final ApplicationService applicationService;

    public ApplicationController(ApplicationService applicationService) {
        this.applicationService = applicationService;
    }

    // Apply for a job
    @PostMapping
    public ResponseEntity<String> applyForJob(
            @RequestBody Application application) {

        int result = applicationService.saveApplication(application);

        if (result > 0) {
            return ResponseEntity.ok(
                "Job application submitted successfully!");
        }

        return ResponseEntity.badRequest().body("Application failed!");
    }

    // Get all applications of a user
    @GetMapping("/{userId}")
    public ResponseEntity<List<Application>> getApplications(
            @PathVariable int userId) {

        return ResponseEntity.ok(
            applicationService.getAllApplications(userId));
    }

    // Get ALL applications with candidate and job details
    @GetMapping("/all")
    public ResponseEntity<List<Map<String, Object>>> getAllApplications() {

        return ResponseEntity.ok(
            applicationService.getAllApplicationsWithDetails());
    }

    // Update application status
    @PutMapping("/{id}")
    public ResponseEntity<String> updateApplicationStatus(
            @PathVariable int id,
            @RequestBody Map<String, String> request) {

        String status = request.get("status");

        int result =
            applicationService.updateApplicationStatus(id, status);

        if (result > 0) {
            return ResponseEntity.ok(
                "Application status updated successfully!");
        }

        return ResponseEntity.notFound().build();
    }

    // Delete application
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteApplication(
            @PathVariable int id) {

        int result = applicationService.deleteApplication(id);

        if (result > 0) {
            return ResponseEntity.ok(
                "Application deleted successfully!");
        }

        return ResponseEntity.notFound().build();
    }

    // Application summary for one user
    @GetMapping("/summary/{userId}")
    public ResponseEntity<Map<String, Integer>> getApplicationSummary(
            @PathVariable int userId) {

        return ResponseEntity.ok(
            applicationService.getApplicationSummary(userId));
    }
}
