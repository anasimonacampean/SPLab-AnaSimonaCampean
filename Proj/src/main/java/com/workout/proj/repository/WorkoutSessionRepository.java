package com.workout.proj.repository;
import com.workout.proj.model.WorkoutSession;
import org.springframework.data.jpa.repository.JpaRepository;
public interface WorkoutSessionRepository extends JpaRepository<WorkoutSession, Long> {}
