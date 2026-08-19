package com.patrick.habit_tracker.service;

import com.patrick.habit_tracker.model.Task;
import com.patrick.habit_tracker.model.TaskStatus;
import com.patrick.habit_tracker.repository.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class TaskService {
    @Autowired
    private TaskRepository taskRepository;

    public List<Task> findAll(){
        return taskRepository.findAll();
    }

    public Task save(Task task){
        task.setCreatedAt(LocalDate.now());
        return taskRepository.save(task);
    }

    public Optional<Task> findById(Integer id){
        return taskRepository.findById(id);
    }

    public boolean deleteById(Integer id){
        if(taskRepository.existsById(id)){
            taskRepository.deleteById(id);
            return true;
        } else{
            return false;
        }
    }

    public Optional<Task> update(Integer id, Task taskData){
        Optional<Task> existing = taskRepository.findById(id);

        if(existing.isPresent()){
            Task task = existing.get();

            task.setTitle(taskData.getTitle());
            task.setDescription(taskData.getDescription());
            task.setPriority(taskData.getPriority());
            task.setDueDate(taskData.getDueDate());
            task.setStatus(taskData.getStatus());

            return Optional.of(taskRepository.save(task));
        } else{
            return Optional.empty();
        }
    }

    public Optional<Task> complete(Integer id){
        Optional<Task> existing = taskRepository.findById(id);

        if(existing.isPresent()){
            Task task = existing.get();

            task.setStatus(TaskStatus.CONCLUIDA);

            return Optional.of(taskRepository.save(task));
        } else{
            return Optional.empty();
        }
    }
}
