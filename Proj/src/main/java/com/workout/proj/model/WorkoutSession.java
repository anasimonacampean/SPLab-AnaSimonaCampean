package com.workout.proj.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

@Entity
public class WorkoutSession {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String title;
    private String note;
    private int durationMinutes;
    private int calories;

    @ManyToOne
    @JoinColumn(name = "week_id")
    @JsonIgnore
    private WorkoutWeek week;

    public WorkoutSession() {}
    public WorkoutSession(String title, String note, int durationMinutes, int calories, WorkoutWeek week) {
        this.title = title;
        this.note = note;
        this.durationMinutes = durationMinutes;
        this.calories = calories;
        this.week = week;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getNote() { return note; }
    public void setNote(String note) { this.note = note; }
    public int getDurationMinutes() { return durationMinutes; }
    public void setDurationMinutes(int durationMinutes) { this.durationMinutes = durationMinutes; }
    public int getCalories() { return calories; }
    public void setCalories(int calories) { this.calories = calories; }
    public WorkoutWeek getWeek() { return week; }
    public void setWeek(WorkoutWeek week) { this.week = week; }
}
