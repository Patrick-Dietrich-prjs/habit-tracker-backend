package com.patrick.habit_tracker.repository;

import com.patrick.habit_tracker.model.Task;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TaskRepository extends JpaRepository<Task, Integer>{
}
