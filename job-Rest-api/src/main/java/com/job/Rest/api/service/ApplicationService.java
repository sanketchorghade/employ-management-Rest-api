package com.job.Rest.api.service;

import java.util.List;

import com.job.Rest.api.entity.JobApplication;


public interface ApplicationService {

    JobApplication applyForJob(Integer jobId,
                               JobApplication application);

    List<JobApplication> getAllApplications();

    JobApplication getApplicationById(Integer id);

    List<JobApplication> getApplicationsByJob(Integer jobId);

    void withdrawApplication(Integer id);
}
