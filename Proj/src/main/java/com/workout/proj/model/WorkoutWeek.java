package com.workout.proj.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
public class WorkoutWeek {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private int weekNumber;

    @ManyToOne
    @JoinColumn(name = "program_id")
    @JsonIgnore
    private WorkoutProgram program;

    @OneToMany(mappedBy = "week", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<WorkoutSession> sessions = new ArrayList<>();

    public WorkoutWeek() {}
    public WorkoutWeek(int weekNumber, WorkoutProgram program) {
        this.weekNumber = weekNumber;
        this.program = program;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public int getWeekNumber() { return weekNumber; }
    public void setWeekNumber(int weekNumber) { this.weekNumber = weekNumber; }
    public WorkoutProgram getProgram() { return program; }
    public void setProgram(WorkoutProgram program) { this.program = program; }
    public List<WorkoutSession> getSessions() { return sessions; }
    public void setSessions(List<WorkoutSession> sessions) { this.sessions = sessions; }
}
