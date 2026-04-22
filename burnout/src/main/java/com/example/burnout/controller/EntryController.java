package com.example.burnout.controller;

import com.example.burnout.entity.Entry;
import com.example.burnout.entity.User;
import com.example.burnout.repo.EntryRepo;
import com.example.burnout.repo.UserRepo;
import com.example.burnout.util.JwtUtil;

import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/entries")
@CrossOrigin(origins = "http://localhost:5173")
public class EntryController {

    private final EntryRepo entryRepo;
    private final UserRepo userRepo;
    private final JwtUtil jwtUtil;

    public EntryController(EntryRepo entryRepo, UserRepo userRepo, JwtUtil jwtUtil) {
        this.entryRepo = entryRepo;
        this.userRepo = userRepo;
        this.jwtUtil = jwtUtil;
    }

    // 🔐 Extract user from JWT
    private User getUser(String token) {

        if (token == null || !token.startsWith("Bearer ")) {
            throw new RuntimeException("Invalid token");
        }

        String email = jwtUtil.extractEmail(token.substring(7));

        return userRepo.findByEmail(email).orElse(null);
    }

    // ✅ Add Entry
    @PostMapping
    public Entry add(@RequestHeader("Authorization") String token,
                     @RequestBody Entry entry) {

        User user = getUser(token);

        entry.setUser(user);
        entry.setDate(LocalDate.now());

        return entryRepo.save(entry);
    }

    // ✅ Get Burnout Status (FIXED VERSION)
    @GetMapping("/burnout")
    public String burnout(@RequestHeader("Authorization") String token) {

        try {
            // 🔐 Get user safely
            User user = getUser(token);

            if (user == null) {
                return "User not found";
            }

            // 📊 Get entries
            List<Entry> list = entryRepo.findByUser(user);

            // ❗ Handle null or empty
            if (list == null || list.isEmpty()) {
                return "No Data";
            }

            Entry last = list.get(list.size() - 1);

            // 🔥 Logic
            if (last.getStudyHours() > 8 && last.getSleepHours() < 5 && last.getMood() <= 2) {
                return "HIGH";
            } else if (last.getStudyHours() > 6) {
                return "MEDIUM";
            } else {
                return "LOW";
            }

        } catch (Exception e) {
            e.printStackTrace(); // 🔥 VERY IMPORTANT
            return "Error";
        }
    }
}