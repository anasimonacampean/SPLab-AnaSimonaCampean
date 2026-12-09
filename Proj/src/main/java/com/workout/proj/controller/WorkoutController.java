package com.workout.proj.controller;

import com.workout.proj.model.WorkoutProgram;
import com.workout.proj.model.WorkoutSession;
import com.workout.proj.model.WorkoutWeek;
import com.workout.proj.repository.WorkoutProgramRepository;
import com.workout.proj.repository.WorkoutSessionRepository;
import com.workout.proj.repository.WorkoutWeekRepository;
import com.workout.proj.summary.WorkoutSummary;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class WorkoutController {

    private final WorkoutProgramRepository programRepo;
    private final WorkoutWeekRepository weekRepo;
    private final WorkoutSessionRepository sessionRepo;

    public WorkoutController(WorkoutProgramRepository programRepo,
                             WorkoutWeekRepository weekRepo,
                             WorkoutSessionRepository sessionRepo) {
        this.programRepo = programRepo;
        this.weekRepo = weekRepo;
        this.sessionRepo = sessionRepo;
    }

    @PostMapping("/programs")
    public WorkoutProgram addProgram(@RequestBody Map<String, Object> body) {
        String name = String.valueOf(body.getOrDefault("name", "Program"));
        String goal = String.valueOf(body.getOrDefault("goal", "Fitness"));
        return programRepo.save(new WorkoutProgram(name, goal));
    }

    @PostMapping("/programs/{programId}/weeks")
    public ResponseEntity<WorkoutWeek> addWeek(@PathVariable Long programId, @RequestBody Map<String, Object> body) {
        return programRepo.findById(programId).map(program -> {
            int weekNumber = Integer.parseInt(String.valueOf(body.getOrDefault("weekNumber", 1)));
            WorkoutWeek week = new WorkoutWeek(weekNumber, program);
            return ResponseEntity.ok(weekRepo.save(week));
        }).orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/weeks/{weekId}/sessions")
    public ResponseEntity<WorkoutSession> addSession(@PathVariable Long weekId, @RequestBody Map<String, Object> body) {
        return weekRepo.findById(weekId).map(week -> {
            String title = String.valueOf(body.getOrDefault("title", "Session"));
            String note = String.valueOf(body.getOrDefault("note", ""));
            int duration = Integer.parseInt(String.valueOf(body.getOrDefault("durationMinutes", 30)));
            int calories = Integer.parseInt(String.valueOf(body.getOrDefault("calories", 200)));
            WorkoutSession session = new WorkoutSession(title, note, duration, calories, week);
            return ResponseEntity.ok(sessionRepo.save(session));
        }).orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/tree")
    public List<WorkoutProgram> viewTree() {
        return programRepo.findAll();
    }

    @GetMapping("/summary")
    public WorkoutSummary getSummary() {
        List<WorkoutProgram> programs = programRepo.findAll();
        List<WorkoutWeek> weeks = weekRepo.findAll();
        List<WorkoutSession> sessions = sessionRepo.findAll();
        int totalMinutes = sessions.stream().mapToInt(WorkoutSession::getDurationMinutes).sum();
        int totalCalories = sessions.stream().mapToInt(WorkoutSession::getCalories).sum();
        return new WorkoutSummary(programs.size(), weeks.size(), sessions.size(), totalMinutes, totalCalories);
    }
}
