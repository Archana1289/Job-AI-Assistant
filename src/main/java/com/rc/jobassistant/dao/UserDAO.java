
package com.rc.jobassistant.dao;

import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.rc.jobassistant.model.User;

@Repository
public class UserDAO {

    private final JdbcTemplate jdbcTemplate;

    public UserDAO(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public int saveUser(User user) {

        String sql = "INSERT INTO users "
                + "(name, email, phone, skills, password) "
                + "VALUES (?, ?, ?, ?, ?)";

        return jdbcTemplate.update(sql,
                user.getName(),
                user.getEmail(),
                user.getPhone(),
                user.getSkills(),
                user.getPassword());
    }

    public List<User> getAllUsers() {

        String sql = "SELECT id, name, email, phone, skills FROM users";

        return jdbcTemplate.query(sql, (rs, rowNum) -> {
            User user = new User();

            user.setId(rs.getInt("id"));
            user.setName(rs.getString("name"));
            user.setEmail(rs.getString("email"));
            user.setPhone(rs.getString("phone"));
            user.setSkills(rs.getString("skills"));

            return user;
        });
    }

    public User getUserById(int id) {

        String sql = "SELECT id, name, email, phone, skills "
                   + "FROM users WHERE id = ?";

        List<User> users = jdbcTemplate.query(sql, (rs, rowNum) -> {
            User user = new User();

            user.setId(rs.getInt("id"));
            user.setName(rs.getString("name"));
            user.setEmail(rs.getString("email"));
            user.setPhone(rs.getString("phone"));
            user.setSkills(rs.getString("skills"));

            return user;
        }, id);

        if (users.isEmpty()) {
            return null;
        }

        return users.get(0);
    }

    public int updateUser(int id, User user) {

        String sql = "UPDATE users SET name=?, email=?, "
                   + "phone=?, skills=? WHERE id=?";

        return jdbcTemplate.update(sql,
                user.getName(),
                user.getEmail(),
                user.getPhone(),
                user.getSkills(),
                id);
    }

    public int updateUserSkills(int id, String skills) {

        String sql = "UPDATE users SET skills = ? WHERE id = ?";

        return jdbcTemplate.update(sql, skills, id);
    }

    public int deleteUser(int id) {

        String sql = "DELETE FROM users WHERE id=?";

        return jdbcTemplate.update(sql, id);
    }

public User getUserByEmail(String email) {

    String sql = "SELECT * FROM users WHERE email = ?";

    List<User> users = jdbcTemplate.query(sql, (rs, rowNum) -> {

        User user = new User();

        user.setId(rs.getInt("id"));
        user.setName(rs.getString("name"));
        user.setEmail(rs.getString("email"));
        user.setPhone(rs.getString("phone"));
        user.setSkills(rs.getString("skills"));
        user.setPassword(rs.getString("password"));

        return user;

    }, email);

    if (users.isEmpty()) {
        return null;
    }

    return users.get(0);
}

}
