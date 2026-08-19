package com.patrick.habit_tracker.controller;

import com.patrick.habit_tracker.model.Task;
import com.patrick.habit_tracker.service.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {
    @Autowired
    private TaskService taskService;

    @GetMapping
    public List<Task> findAll(){
        return taskService.findAll();
    }

    @PostMapping
    public ResponseEntity<Task> save(@RequestBody Task task){
        Task saved = taskService.save(task);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Task> findById(@PathVariable Integer id){
        Optional<Task> task = taskService.findById(id);

        if(task.isPresent()){
            return ResponseEntity.ok(task.get());
        } else{
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteById(@PathVariable Integer id){
        boolean deleted = taskService.deleteById(id);

        if(deleted){
            return ResponseEntity.noContent().build();
        } else{
            return ResponseEntity.notFound().build();
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<Task> update(@PathVariable Integer id, @RequestBody Task taskData){
        Optional<Task> task = taskService.update(id, taskData);

        if(task.isPresent()){
            return ResponseEntity.ok(task.get());
        } else{
            return ResponseEntity.notFound().build();
        }
    }

    @PatchMapping("/{id}/complete")
    public ResponseEntity<Task> complete(@PathVariable Integer id){
        Optional<Task> task = taskService.complete(id);

        if(task.isPresent()){
            return ResponseEntity.ok(task.get());
        } else{
            return ResponseEntity.notFound().build();
        }
    }
}
