package com.workout.proj.model;

import java.util.ArrayList;
import java.util.List;

public class WorkoutProgram {
    private Long id;
    private String name;
    private String goal;
    private List<WorkoutWeek> weeks = new ArrayList<>();

    public WorkoutProgram() {}

    public WorkoutProgram(Long id, String name, String goal) {
        this.id = id;
        this.name = name;
        this.goal = goal;
    }

    public void addWeek(WorkoutWeek week) {
        this.weeks.add(week);
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getGoal() { return goal; }
    public void setGoal(String goal) { this.goal = goal; }
    public List<WorkoutWeek> getWeeks() { return weeks; }
    public void setWeeks(List<WorkoutWeek> weeks) { this.weeks = weeks; }
}
