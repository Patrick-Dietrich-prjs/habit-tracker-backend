package com.patrick.habit_tracker.repository;

import com.patrick.habit_tracker.model.DailyReport;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.Optional;

public interface DailyReportRepository extends JpaRepository<DailyReport, Integer>{
    public Optional<DailyReport> findByReportDate(LocalDate date);
}
