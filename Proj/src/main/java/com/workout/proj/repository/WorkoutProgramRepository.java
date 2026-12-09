package com.workout.proj.repository;
import com.workout.proj.model.WorkoutProgram;
import org.springframework.data.jpa.repository.JpaRepository;
public interface WorkoutProgramRepository extends JpaRepository<WorkoutProgram, Long> {}
