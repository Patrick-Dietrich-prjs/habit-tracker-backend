package com.patrick.habit_tracker.controller;

import com.patrick.habit_tracker.model.HabitLog;
import com.patrick.habit_tracker.service.HabitLogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/habit-logs")
public class HabitLogController {
    @Autowired
    private HabitLogService habitLogService;

    @PostMapping("/{habitId}")
    public ResponseEntity<HabitLog> checkIn(@PathVariable Integer habitId, @RequestBody LocalDate doneDate){
        Optional<HabitLog> habitLog = habitLogService.checkIn(habitId, doneDate);

        if(habitLog.isPresent()){
            return ResponseEntity.status(HttpStatus.CREATED).body(habitLog.get());
        } else{
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/{habitId}")
    public ResponseEntity<List<HabitLog>> findByHabit(@PathVariable Integer habitId){
        List<HabitLog> habitLogs = habitLogService.findByHabit(habitId);

        if (habitLogs == null){
            return ResponseEntity.notFound().build();
        } else{
            return ResponseEntity.ok(habitLogs);
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteById(@PathVariable Integer id){
        boolean deleted = habitLogService.deleteById(id);

        if(deleted){
            return ResponseEntity.noContent().build();
        } else{
            return ResponseEntity.notFound().build();
        }
    }
}
