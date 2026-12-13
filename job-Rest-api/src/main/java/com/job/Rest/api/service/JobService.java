package com.job.Rest.api.service;

import java.util.List;

import com.job.Rest.api.entity.Job;


public interface JobService {

    Job addJob(Job job);

    List<Job> getAllJobs();

    Job getJobById(Integer id);

    Job updateJob(Integer id, Job job);

    void deleteJob(Integer id);
}
