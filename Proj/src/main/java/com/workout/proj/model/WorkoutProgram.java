package com.workout.proj.model;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
public class WorkoutProgram {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String goal;

    @OneToMany(mappedBy = "program", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<WorkoutWeek> weeks = new ArrayList<>();

    public WorkoutProgram() {}
    public WorkoutProgram(String name, String goal) {
        this.name = name;
        this.goal = goal;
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
