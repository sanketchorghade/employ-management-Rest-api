package com.job.Rest.api.serviceImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.job.Rest.api.entity.Job;
import com.job.Rest.api.repository.JobRepository;
import com.job.Rest.api.service.JobService;



@Service
public class JobServiceImpl implements JobService {

    @Autowired
    private JobRepository jobRepository;

    @Override
    public Job addJob(Job job) {
        return jobRepository.save(job);
    }

    @Override
    public List<Job> getAllJobs() {
        return jobRepository.findAll();
    }

    @Override
    public Job getJobById(Integer id) {
        return jobRepository.findById(id)
                .orElseThrow(() ->
                    new RuntimeException("Job not found: " + id));
    }

    @Override
    public Job updateJob(Integer id, Job job) {

        Job existingJob = getJobById(id);

        existingJob.setTitle(job.getTitle());
        existingJob.setCompanyName(job.getCompanyName());
        existingJob.setLocation(job.getLocation());
        existingJob.setSalary(job.getSalary());
        existingJob.setDescription(job.getDescription());
        existingJob.setExperience(job.getExperience());

        return jobRepository.save(existingJob);
    }

    @Override
    public void deleteJob(Integer id) {

        Job job = getJobById(id);

        jobRepository.delete(job);
    }
}