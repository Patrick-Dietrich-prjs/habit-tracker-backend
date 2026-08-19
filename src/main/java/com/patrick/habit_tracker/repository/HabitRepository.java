package com.patrick.habit_tracker.repository;

import com.patrick.habit_tracker.model.Habit;
import org.springframework.data.jpa.repository.JpaRepository;

public interface HabitRepository extends JpaRepository<Habit, Integer>{
}
