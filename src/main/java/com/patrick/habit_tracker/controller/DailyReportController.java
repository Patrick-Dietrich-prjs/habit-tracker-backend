package com.patrick.habit_tracker.controller;

import com.patrick.habit_tracker.model.DailyReport;
import com.patrick.habit_tracker.service.DailyReportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/daily-reports")
public class DailyReportController {
    @Autowired
    private DailyReportService dailyReportService;

    @GetMapping("/today")
    public ResponseEntity<DailyReport> findOrCreateToday(){
        DailyReport dailyReport = dailyReportService.findOrCreateToday();

        return ResponseEntity.ok(dailyReport);
    }

    @GetMapping
    public List<DailyReport> findAll(){
        return dailyReportService.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<DailyReport> findById(@PathVariable Integer id){
        Optional<DailyReport> exists = dailyReportService.findById(id);

        if(exists.isPresent()){
            return ResponseEntity.ok(exists.get());
        } else{
            return ResponseEntity.notFound().build();
        }
    }

    @PatchMapping("/{id}/comment")
    public ResponseEntity<DailyReport> updateComment(@PathVariable Integer id, @RequestBody String comment){
        Optional<DailyReport> updated = dailyReportService.updateComment(id, comment);

        if(updated.isPresent()){
            return ResponseEntity.ok(updated.get());
        } else{
            return ResponseEntity.notFound().build();
        }
    }
}
