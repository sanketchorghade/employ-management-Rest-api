package com.job.Rest.api.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.job.Rest.api.entity.JobApplication;


public interface ApplicationRepository
        extends JpaRepository<JobApplication, Integer> {

    List<JobApplication> findByJobId(Integer jobId);
}
