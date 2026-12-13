package com.job.Rest.api.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.job.Rest.api.entity.Job;


public interface JobRepository
        extends JpaRepository<Job, Integer> {

}
