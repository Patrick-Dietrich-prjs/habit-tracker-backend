package com.patrick.habit_tracker.service;

import com.patrick.habit_tracker.model.Habit;
import com.patrick.habit_tracker.model.HabitLog;
import com.patrick.habit_tracker.repository.HabitLogRepository;
import com.patrick.habit_tracker.repository.HabitRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class HabitLogService {
    @Autowired
    private HabitLogRepository habitLogRepository;
    @Autowired
    private HabitRepository habitRepository;

    public Optional<HabitLog> checkIn(Integer habitId, LocalDate doneDate){
        Optional<Habit> existing = habitRepository.findById(habitId);

        if(existing.isPresent()){
            Habit habit = existing.get();
            HabitLog habitLog = new HabitLog();

            habitLog.setHabit(habit);
            habitLog.setDoneDate(doneDate);

            return Optional.of(habitLogRepository.save(habitLog));
        } else{
            return Optional.empty();
        }
    }

    public List<HabitLog> findByHabit(Integer habitId){
        Optional<Habit> existing = habitRepository.findById(habitId);

        if(existing.isPresent()){
            List<HabitLog> habitLogs = habitLogRepository.findByHabit(existing.get());

            return habitLogs;
        } else{
            return null;
        }
    }

    public boolean deleteById(Integer id){
        if(habitLogRepository.existsById(id)){
            habitLogRepository.deleteById(id);
            return true;
        } else{
            return false;
        }
    }
}
