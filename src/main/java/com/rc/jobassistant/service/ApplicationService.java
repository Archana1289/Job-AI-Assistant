
package com.rc.jobassistant.service;

import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.rc.jobassistant.dao.ApplicationDAO;
import com.rc.jobassistant.model.Application;

@Service
public class ApplicationService {

    private final ApplicationDAO applicationDAO;

    public ApplicationService(ApplicationDAO applicationDAO) {
        this.applicationDAO = applicationDAO;
    }

    public int saveApplication(Application application) {
        return applicationDAO.saveApplication(application);
    }

    public List<Application> getAllApplications(int userId) {
        return applicationDAO.getAllApplications(userId);
    }

    public int updateApplicationStatus(int id, String status) {
        return applicationDAO.updateApplicationStatus(id, status);
    }

    public int deleteApplication(int id) {
        return applicationDAO.deleteApplication(id);
    }

    public Map<String, Integer> getApplicationSummary(int userId) {
        return applicationDAO.getApplicationSummary(userId);
    }

    // Get all candidates' applications with job details
    public List<Map<String, Object>> getAllApplicationsWithDetails() {
        return applicationDAO.getAllApplicationsWithDetails();
    }
}
