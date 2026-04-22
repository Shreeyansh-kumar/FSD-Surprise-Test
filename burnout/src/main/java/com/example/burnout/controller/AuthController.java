package com.example.burnout.controller;

import com.example.burnout.entity.User;
import com.example.burnout.repo.UserRepo;
import com.example.burnout.util.JwtUtil;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "http://localhost:5173")
public class AuthController {

    private final UserRepo userRepo;
    private final JwtUtil jwtUtil;

    public AuthController(UserRepo userRepo, JwtUtil jwtUtil) {
        this.userRepo = userRepo;
        this.jwtUtil = jwtUtil;
    }

    @PostMapping("/register")
    public String register(@RequestBody User user) {
        userRepo.save(user);
        return "Registered";
    }

    @PostMapping("/login")
    public String login(@RequestBody User user) {

        System.out.println("LOGIN EMAIL: " + user.getEmail());
        System.out.println("LOGIN PASSWORD: " + user.getPassword());

        try {
            User u = userRepo.findByEmail(user.getEmail()).orElse(null);

            if (u == null) {
                System.out.println("User not found");
                return "User not found";
            }

            if (!u.getPassword().equals(user.getPassword())) {
                System.out.println("Password mismatch");
                return "Invalid credentials";
            }

            System.out.println("Login successful");
            return jwtUtil.generateToken(u.getEmail());

        } catch (Exception e) {
            e.printStackTrace(); // 🔥 VERY IMPORTANT
            return "Error";
        }
    }
}