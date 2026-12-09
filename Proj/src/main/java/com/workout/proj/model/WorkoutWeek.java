package com.workout.proj.model;

import java.util.ArrayList;
import java.util.List;

public class WorkoutWeek {
    private Long id;
    private int weekNumber;
    private List<WorkoutSession> sessions = new ArrayList<>();

    public WorkoutWeek() {}

    public WorkoutWeek(Long id, int weekNumber) {
        this.id = id;
        this.weekNumber = weekNumber;
    }

    public void addSession(WorkoutSession session) {
        this.sessions.add(session);
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public int getWeekNumber() { return weekNumber; }
    public void setWeekNumber(int weekNumber) { this.weekNumber = weekNumber; }
    public List<WorkoutSession> getSessions() { return sessions; }
    public void setSessions(List<WorkoutSession> sessions) { this.sessions = sessions; }
}
