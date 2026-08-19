package com.patrick.habit_tracker.repository;

import com.patrick.habit_tracker.model.Habit;
import com.patrick.habit_tracker.model.HabitLog;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface HabitLogRepository extends JpaRepository<HabitLog, Integer>{
    public List<HabitLog> findByHabit(Habit habit);
}
