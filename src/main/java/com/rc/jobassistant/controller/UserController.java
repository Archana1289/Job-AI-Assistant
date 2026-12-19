
package com.rc.jobassistant.controller;

import java.util.List;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.rc.jobassistant.model.User;
import com.rc.jobassistant.service.UserService;
import com.rc.jobassistant.security.JwtService;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.CrossOrigin;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/api/users")
public class UserController {


    private final UserService userService;
    private final JwtService jwtService;

    public UserController(UserService userService, JwtService jwtService) {
        this.userService = userService;
        this.jwtService = jwtService;
    }

    // POST API - Register User
    @PostMapping
    public String registerUser(@Valid @RequestBody User user) {

        int result = userService.saveUser(user);

        if (result > 0) {
            return "User registered successfully!";
        }

        return "User registration failed!";
    }

    // GET API - Fetch All Users
    @GetMapping
    public List<User> getAllUsers() {
        return userService.getAllUsers();
    }

    // GET API - Fetch User By ID
    @GetMapping("/{id}")
    public ResponseEntity<User> getUserById(@PathVariable int id) {

        User user = userService.getUserById(id);

        if (user == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(user);
    }

    // PUT API - Update User
    @PutMapping("/{id}")
    public String updateUser(@PathVariable int id,
                             @RequestBody User user) {

        int result = userService.updateUser(id, user);

        if (result > 0) {
            return "User updated successfully!";
        }

        return "User not found!";
    }

    // DELETE API - Delete User
    @DeleteMapping("/{id}")
    public String deleteUser(@PathVariable int id) {

        int result = userService.deleteUser(id);

        if (result > 0) {
            return "User deleted successfully!";
        }

        return "User not found!";
    }

    // POST API - Login User
    @PostMapping("/login")
    public ResponseEntity<?> loginUser(@RequestBody User user) {

        User loggedInUser = userService.authenticateUser(
                user.getEmail(),
                user.getPassword()
        );

        if (loggedInUser == null) {
            return ResponseEntity.status(401)
                    .body("Invalid email or password");
        }

        String token = jwtService.generateToken(
                loggedInUser.getEmail()
        );

        return ResponseEntity.ok(
                Map.of(
                        "message", "Login successful",
                        "token", token,
                        "user", loggedInUser
                )
        );
    }
}
