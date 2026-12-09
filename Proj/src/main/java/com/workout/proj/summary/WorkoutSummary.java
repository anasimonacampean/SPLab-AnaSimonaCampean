package com.workout.proj.summary;

public class WorkoutSummary {
    private int totalPrograms;
    private int totalWeeks;
    private int totalSessions;
    private int totalDurationMinutes;
    private int totalCalories;

    public WorkoutSummary(int totalPrograms, int totalWeeks, int totalSessions, int totalDurationMinutes, int totalCalories) {
        this.totalPrograms = totalPrograms;
        this.totalWeeks = totalWeeks;
        this.totalSessions = totalSessions;
        this.totalDurationMinutes = totalDurationMinutes;
        this.totalCalories = totalCalories;
    }

    public int getTotalPrograms() { return totalPrograms; }
    public int getTotalWeeks() { return totalWeeks; }
    public int getTotalSessions() { return totalSessions; }
    public int getTotalDurationMinutes() { return totalDurationMinutes; }
    public int getTotalCalories() { return totalCalories; }
}
