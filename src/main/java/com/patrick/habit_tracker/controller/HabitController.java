package com.patrick.habit_tracker.controller;

import com.patrick.habit_tracker.model.Habit;
import com.patrick.habit_tracker.service.HabitService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/habits")
public class HabitController {
    @Autowired
    private HabitService habitService;

    @GetMapping
    public List<Habit> findAll(){
        return habitService.findAll();
    }

    @PostMapping
    public ResponseEntity<Habit> save(@RequestBody Habit habit) {
        Habit saved = habitService.save(habit);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Habit> findById(@PathVariable Integer id){
        Optional<Habit> habit = habitService.findById(id);
        if(habit.isPresent()){
            return ResponseEntity.ok(habit.get());
        } else{
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteById(@PathVariable Integer id){
        boolean deleted = habitService.deleteById(id);

        if(deleted){
            return ResponseEntity.noContent().build();
        } else{
            return ResponseEntity.notFound().build();
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<Habit> update(@PathVariable Integer id, @RequestBody Habit habitData){
        Optional<Habit> updated = habitService.update(id, habitData);

        if(updated.isPresent()){
            return ResponseEntity.ok(updated.get());
        } else{
            return ResponseEntity.notFound().build();
        }
    }
}
