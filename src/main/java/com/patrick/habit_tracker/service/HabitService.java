package com.patrick.habit_tracker.service;

import com.patrick.habit_tracker.model.Habit;
import com.patrick.habit_tracker.repository.HabitRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class HabitService {
    @Autowired
    private HabitRepository habitRepository;

    public List<Habit> findAll(){
        return habitRepository.findAll();
    }

    public Habit save(Habit habit){
        habit.setCreatedAt(LocalDate.now());
        return habitRepository.save(habit);
    }

    public Optional<Habit> findById(Integer id){
        return habitRepository.findById(id);
    }

    public boolean deleteById(Integer id){
        if(habitRepository.existsById(id)){
            habitRepository.deleteById(id);
            return true;
        } else{
            return false;
        }
    }

    public Optional<Habit> update(Integer id, Habit habitData){
        Optional<Habit> existing = habitRepository.findById(id);

        if(existing.isPresent()){
            Habit habit = existing.get();

            habit.setName(habitData.getName());
            habit.setDescription(habitData.getDescription());
            habit.setCategory(habitData.getCategory());
            habit.setActive(habitData.isActive());

            return Optional.of(habitRepository.save(habit));
        } else{
            return Optional.empty();
        }
    }
}
