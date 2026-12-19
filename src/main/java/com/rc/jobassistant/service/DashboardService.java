
package com.rc.jobassistant.service;

import java.util.Map;

import org.springframework.stereotype.Service;

import com.rc.jobassistant.dao.DashboardDAO;

@Service
public class DashboardService {

    private final DashboardDAO dashboardDAO;

    public DashboardService(DashboardDAO dashboardDAO) {
        this.dashboardDAO = dashboardDAO;
    }

    public Map<String, Integer> getDashboardSummary() {
        return dashboardDAO.getDashboardSummary();
    }
}
