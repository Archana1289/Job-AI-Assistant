
package com.rc.jobassistant.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.rc.jobassistant.dao.UserDAO;
import com.rc.jobassistant.model.User;

@Service
public class UserService {

    private final UserDAO userDAO;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserDAO userDAO,
                       PasswordEncoder passwordEncoder) {
        this.userDAO = userDAO;
        this.passwordEncoder = passwordEncoder;
    }

    public int saveUser(User user) {

        // Check whether email already exists
        User existingUser = userDAO.getUserByEmail(user.getEmail());

        if (existingUser != null) {
            throw new IllegalArgumentException(
                "Email already registered! Please login."
            );
        }

        // Encrypt password
        String encodedPassword =
                passwordEncoder.encode(user.getPassword());

        user.setPassword(encodedPassword);

        return userDAO.saveUser(user);
    }

    public List<User> getAllUsers() {
        return userDAO.getAllUsers();
    }

    public User getUserById(int id) {
        return userDAO.getUserById(id);
    }

    public int updateUser(int id, User user) {
        return userDAO.updateUser(id, user);
    }

    public int deleteUser(int id) {
        return userDAO.deleteUser(id);
    }

    public int updateUserSkills(int id, String skills) {
        return userDAO.updateUserSkills(id, skills);
    }

    public User authenticateUser(String email, String rawPassword) {

        User user = userDAO.getUserByEmail(email);

        if (user == null) {
            return null;
        }

        boolean passwordMatches = passwordEncoder.matches(
                rawPassword,
                user.getPassword()
        );

        if (passwordMatches) {
            user.setPassword(null);
            return user;
        }

        return null;
    }
}
