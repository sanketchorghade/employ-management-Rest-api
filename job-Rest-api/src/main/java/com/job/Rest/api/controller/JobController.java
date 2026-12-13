package com.job.Rest.api.controller;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.job.Rest.api.entity.Job;
import com.job.Rest.api.service.JobService;



@RestController
@RequestMapping("/jobs")
public class JobController {

    @Autowired
    private JobService jobService;

    // Add new job
    @PostMapping
    public Job addJob(@RequestBody Job job) {
        return jobService.addJob(job);
    }

    // Get all jobs
    @GetMapping
    public List<Job> getAllJobs() {
        return jobService.getAllJobs();
    }

    // Get job by ID
    @GetMapping("/{id}")
    public Job getJobById(@PathVariable Integer id) {
        return jobService.getJobById(id);
    }

    // Update job
    @PutMapping("/{id}")
    public Job updateJob(
            @PathVariable Integer id,
            @RequestBody Job job) {

        return jobService.updateJob(id, job);
    }

    // Delete job
    @DeleteMapping("/{id}")
    public String deleteJob(@PathVariable Integer id) {

        jobService.deleteJob(id);

        return "Job deleted successfully";
    }
}
