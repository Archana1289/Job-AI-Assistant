
package com.rc.jobassistant.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.rc.jobassistant.dao.jobDAO;
import com.rc.jobassistant.model.job;

@Service
public class JobService {

    private final jobDAO jobDAO;

    public JobService(jobDAO jobDAO) {
        this.jobDAO = jobDAO;
    }

    // Save Job
    public int saveJob(job job) {
        return jobDAO.saveJob(job);
    }

    // Get All Jobs
    public List<job> getAllJobs() {
        return jobDAO.getAllJobs();
    }

 // Get Job By ID
 public job getJobById(int id) {
     return jobDAO.getJobById(id);
 }

public int updateJob(int id, job j) {
    return jobDAO.updateJob(id, j);
}

public int deleteJob(int id) {
    return jobDAO.deleteJob(id);
}
}