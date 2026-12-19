
package com.rc.jobassistant.dao;

import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.rc.jobassistant.model.job;

@Repository
public class jobDAO {

    private final JdbcTemplate jdbcTemplate;

    public jobDAO(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    // Save Job
    public int saveJob(job job) {

        String sql = "INSERT INTO jobs "
                + "(title, company, location, description, required_skills, salary) "
                + "VALUES (?, ?, ?, ?, ?, ?)";

        return jdbcTemplate.update(sql,
                job.getTitle(),
                job.getCompany(),
                job.getLocation(),
                job.getDescription(),
                job.getRequiredSkills(),
                job.getSalary());
    }

    // Get All Jobs
    public List<job> getAllJobs() {

        String sql = "SELECT * FROM jobs";

        return jdbcTemplate.query(sql, (rs, rowNum) -> {

            job job = new job();

            job.setId(rs.getInt("id"));
            job.setTitle(rs.getString("title"));
            job.setCompany(rs.getString("company"));
            job.setLocation(rs.getString("location"));
            job.setDescription(rs.getString("description"));
            job.setRequiredSkills(rs.getString("required_skills"));
            job.setSalary(rs.getString("salary"));

            return job;
        });
    }

public job getJobById(int id) {

    String sql = "SELECT * FROM jobs WHERE id = ?";

    List<job> jobs = jdbcTemplate.query(sql, (rs, rowNum) -> {

        job j = new job();

        j.setId(rs.getInt("id"));
        j.setTitle(rs.getString("title"));
        j.setCompany(rs.getString("company"));
        j.setLocation(rs.getString("location"));
        j.setDescription(rs.getString("description"));
        j.setRequiredSkills(rs.getString("required_skills"));
        j.setSalary(rs.getString("salary"));

        return j;
    }, id);

    if (jobs.isEmpty()) {
        return null;
    }

    return jobs.get(0);
}

public int updateJob(int id, job j) {

    String sql = "UPDATE jobs SET title=?, company=?, location=?, "
            + "description=?, required_skills=?, salary=? WHERE id=?";

    return jdbcTemplate.update(sql,
            j.getTitle(),
            j.getCompany(),
            j.getLocation(),
            j.getDescription(),
            j.getRequiredSkills(),
            j.getSalary(),
            id);
}

public int deleteJob(int id) {

    String sql = "DELETE FROM jobs WHERE id = ?";

    return jdbcTemplate.update(sql, id);
}
}