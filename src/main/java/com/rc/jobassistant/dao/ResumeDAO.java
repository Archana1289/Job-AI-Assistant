
package com.rc.jobassistant.dao;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.rc.jobassistant.model.Resume;
import java.util.List;
import java.sql.PreparedStatement;
import java.sql.Statement;

import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;

@Repository
public class ResumeDAO {

    private final JdbcTemplate jdbcTemplate;

    public ResumeDAO(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public int saveResume(Resume resume) {

        String sql = "INSERT INTO resumes "
                + "(user_id, file_name, file_path) "
                + "VALUES (?, ?, ?)";

        KeyHolder keyHolder = new GeneratedKeyHolder();

        jdbcTemplate.update(connection -> {

            PreparedStatement ps = connection.prepareStatement(
                    sql,
                    Statement.RETURN_GENERATED_KEYS
            );

            ps.setInt(1, resume.getUserId());
            ps.setString(2, resume.getFileName());
            ps.setString(3, resume.getFilePath());

            return ps;

        }, keyHolder);

        Number key = keyHolder.getKey();

        if (key == null) {
            throw new IllegalStateException("Resume ID was not generated");
        }

        return key.intValue();
    }
    public Resume getResumeById(int id) {

        String sql = "SELECT * FROM resumes WHERE id = ?";

        List<Resume> resumes = jdbcTemplate.query(sql, (rs, rowNum) -> {

            Resume resume = new Resume();

            resume.setId(rs.getInt("id"));
            resume.setUserId(rs.getInt("user_id"));
            resume.setFileName(rs.getString("file_name"));
            resume.setFilePath(rs.getString("file_path"));
            resume.setUploadedAt(rs.getTimestamp("uploaded_at"));

            return resume;

        }, id);

        if (resumes.isEmpty()) {
            return null;
        }

        return resumes.get(0);
    }
}