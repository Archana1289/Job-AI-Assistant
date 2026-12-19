
package com.rc.jobassistant.dao;

import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import com.rc.jobassistant.model.Application;
import java.util.Map;
import java.util.HashMap;

@Repository
public class ApplicationDAO {

    private final JdbcTemplate jdbcTemplate;

    public ApplicationDAO(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public int saveApplication(Application application) {

        String sql = "INSERT INTO applications (user_id, job_id, status) VALUES (?, ?, ?)";

        return jdbcTemplate.update(
                sql,
                application.getUserId(),
                application.getJobId(),
                application.getStatus()
        );
    }

    public List<Application> getAllApplications(int userId) {

        String sql = "SELECT * FROM applications WHERE user_id = ?";

        RowMapper<Application> rowMapper = (rs, rowNum) -> {
            Application application = new Application();

            application.setId(rs.getInt("id"));
            application.setUserId(rs.getInt("user_id"));
            application.setJobId(rs.getInt("job_id"));
            application.setApplicationDate(rs.getTimestamp("application_date"));
            application.setStatus(rs.getString("status"));

            return application;
        };

        return jdbcTemplate.query(sql, rowMapper, userId);
    }

    public int updateApplicationStatus(int id, String status) {

        System.out.println("Application ID: " + id);
        System.out.println("New Status: " + status);

        String sql = "UPDATE applications SET status = ? WHERE id = ?";

        int result = jdbcTemplate.update(sql, status, id);

        System.out.println("DAO Update Result: " + result);

        return result;
    }
    public int deleteApplication(int id) {

        String sql = "DELETE FROM applications WHERE id = ?";

        return jdbcTemplate.update(sql, id);
    }
    public List<Map<String, Object>> getAllApplicationsWithDetails() {

        String sql = """
            SELECT
                a.id AS applicationId,
                u.id AS candidateId,
                u.name AS candidateName,
                u.email AS candidateEmail,
                j.title AS jobTitle,
                j.company AS company,
                a.application_date AS applicationDate,
                a.status AS status
            FROM applications a
            JOIN users u ON a.user_id = u.id
            JOIN jobs j ON a.job_id = j.id
            ORDER BY a.application_date DESC
            """;

        return jdbcTemplate.queryForList(sql);
    }
    public Map<String, Integer> getApplicationSummary(int userId) {

        String sql = "SELECT status, COUNT(*) AS total " +
                     "FROM applications WHERE user_id = ? GROUP BY status";

        Map<String, Integer> summary = new HashMap<>();

        List<Map<String, Object>> rows =
                jdbcTemplate.queryForList(sql, userId);

        for (Map<String, Object> row : rows) {
            String status = (String) row.get("status");
            Integer total = ((Number) row.get("total")).intValue();

            summary.put(status, total);
        }

        return summary;
    }
}