package com.job.Rest.api.serviceImpl;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.job.Rest.api.entity.Job;
import com.job.Rest.api.entity.JobApplication;
import com.job.Rest.api.repository.ApplicationRepository;
import com.job.Rest.api.repository.JobRepository;
import com.job.Rest.api.service.ApplicationService;



@Service
public class ApplicationServiceImpl
        implements ApplicationService {

    @Autowired
    private ApplicationRepository applicationRepository;

    @Autowired
    private JobRepository jobRepository;

    @Override
    public JobApplication applyForJob(
            Integer jobId, JobApplication application) {

        Job job = jobRepository.findById(jobId)
                .orElseThrow(() ->
                    new RuntimeException("Job not found"));

        application.setJob(job);

        return applicationRepository.save(application);
    }

    @Override
    public List<JobApplication> getAllApplications() {
        return applicationRepository.findAll();
    }

    @Override
    public JobApplication getApplicationById(Integer id) {
        return applicationRepository.findById(id)
                .orElseThrow(() ->
                    new RuntimeException("Application not found"));
    }

    @Override
    public List<JobApplication> getApplicationsByJob(
            Integer jobId) {

        return applicationRepository.findByJobId(jobId);
    }

    @Override
    public void withdrawApplication(Integer id) {

        JobApplication application = getApplicationById(id);

        applicationRepository.delete(application);
    }
}
