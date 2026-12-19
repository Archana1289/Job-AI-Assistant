
package com.rc.jobassistant.dao;

import java.util.LinkedHashMap;
import java.util.Map;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class DashboardDAO {

    private final JdbcTemplate jdbcTemplate;

    public DashboardDAO(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public Map<String, Integer> getDashboardSummary() {

        Map<String, Integer> summary = new LinkedHashMap<>();

        Integer totalUsers = jdbcTemplate.queryForObject(
                "SELECT COUNT(*) FROM users", Integer.class);

        Integer totalJobs = jdbcTemplate.queryForObject(
                "SELECT COUNT(*) FROM jobs", Integer.class);

        Integer totalApplications = jdbcTemplate.queryForObject(
                "SELECT COUNT(*) FROM applications", Integer.class);

        Integer totalResumes = jdbcTemplate.queryForObject(
                "SELECT COUNT(*) FROM resumes", Integer.class);

        summary.put("totalUsers", totalUsers);
        summary.put("totalJobs", totalJobs);
        summary.put("totalApplications", totalApplications);
        summary.put("totalResumes", totalResumes);

        return summary;
    }
}
