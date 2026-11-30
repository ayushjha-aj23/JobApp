package com.JobApp.job;

import java.util.List;

public interface JobService {
    List<Job> getAllJobs();
    Job getJobById(Long id);
    void createJob(Job job);
    boolean updateJobById(Long id, Job updatedJob);
    boolean deleteJobById(Long id);
}
