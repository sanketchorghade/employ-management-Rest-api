package com.job.Rest.api.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.job.Rest.api.entity.JobApplication;
import com.job.Rest.api.service.ApplicationService;



@RestController
@RequestMapping("/applications")
public class ApplicationController {

    @Autowired
    private ApplicationService applicationService;

    // Apply for a job
    @PostMapping("/{jobId}")
    public JobApplication applyForJob(
            @PathVariable Integer jobId,
            @RequestBody JobApplication application) {

        return applicationService.applyForJob(jobId, application);
    }

    // Get all applications
    @GetMapping
    public List<JobApplication> getAllApplications() {
        return applicationService.getAllApplications();
    }

    // Get application by ID
    @GetMapping("/{id}")
    public JobApplication getApplicationById(
            @PathVariable Integer id) {

        return applicationService.getApplicationById(id);
    }

    // Get applications for a particular job
    @GetMapping("/job/{jobId}")
    public List<JobApplication> getApplicationsByJob(
            @PathVariable Integer jobId) {

        return applicationService.getApplicationsByJob(jobId);
    }

    // Withdraw application
    @DeleteMapping("/{id}")
    public String withdrawApplication(
            @PathVariable Integer id) {

        applicationService.withdrawApplication(id);

        return "Application withdrawn successfully";
    }
}
