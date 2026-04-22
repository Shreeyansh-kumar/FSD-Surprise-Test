package com.example.burnout.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
public class Entry {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private double studyHours;
    private double sleepHours;
    private int mood;
    private int stress;
    private LocalDate date;

    @ManyToOne
    private User user;

    // getters & setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public double getStudyHours() { return studyHours; }
    public void setStudyHours(double studyHours) { this.studyHours = studyHours; }

    public double getSleepHours() { return sleepHours; }
    public void setSleepHours(double sleepHours) { this.sleepHours = sleepHours; }

    public int getMood() { return mood; }
    public void setMood(int mood) { this.mood = mood; }

    public int getStress() { return stress; }
    public void setStress(int stress) { this.stress = stress; }

    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }

    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }
}