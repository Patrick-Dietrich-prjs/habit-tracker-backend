package com.patrick.habit_tracker.service;

import com.patrick.habit_tracker.model.DailyReport;
import com.patrick.habit_tracker.repository.DailyReportRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class DailyReportService {
    @Autowired
    private DailyReportRepository dailyReportRepository;

    public DailyReport findOrCreateToday(){
        Optional<DailyReport> exists = dailyReportRepository.findByReportDate(LocalDate.now());

        if(exists.isPresent()){
            DailyReport report = exists.get();
            return report;
        } else{
            DailyReport report = new DailyReport();

            report.setReportDate(LocalDate.now());
            report.setCreatedAt(LocalDate.now());

            return dailyReportRepository.save(report);
        }
    }

    public List<DailyReport> findAll(){
        return dailyReportRepository.findAll();
    }

    public Optional<DailyReport> findById(Integer id){
        return dailyReportRepository.findById(id);
    }

    public Optional<DailyReport> updateComment(Integer id, String comment){
        Optional<DailyReport> exists = dailyReportRepository.findById(id);

        if(exists.isPresent()){
            DailyReport dailyReport = exists.get();

            dailyReport.setComment(comment);

            return Optional.of(dailyReportRepository.save(dailyReport));
        } else{
            return Optional.empty();
        }
    }
}
