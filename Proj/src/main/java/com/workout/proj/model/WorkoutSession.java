package com.workout.proj.model;

public class WorkoutSession {
    private Long id;
    private String title;
    private String note;
    private int durationMinutes;
    private int calories;

    public WorkoutSession() {}

    public WorkoutSession(Long id, String title, String note, int durationMinutes, int calories) {
        this.id = id;
        this.title = title;
        this.note = note;
        this.durationMinutes = durationMinutes;
        this.calories = calories;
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
}
