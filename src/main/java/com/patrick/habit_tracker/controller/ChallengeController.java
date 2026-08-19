package com.patrick.habit_tracker.controller;

import com.patrick.habit_tracker.model.Challenge;
import com.patrick.habit_tracker.service.ChallengeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/challenges")
public class ChallengeController {
    @Autowired
    private ChallengeService challengeService;

    @GetMapping
    public List<Challenge> findAll(){
        return challengeService.findAll();
    }

    @PostMapping
    public ResponseEntity<Challenge> save(@RequestBody Challenge challenge){
        Challenge saved = challengeService.save(challenge);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Challenge> findById(@PathVariable Integer id){
        Optional<Challenge> challenge = challengeService.findById(id);

        if(challenge.isPresent()){
            return ResponseEntity.ok(challenge.get());
        } else{
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteById(@PathVariable Integer id){
        boolean deleted = challengeService.deleteById(id);

        if(deleted){
            return ResponseEntity.noContent().build();
        } else{
            return ResponseEntity.notFound().build();
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<Challenge> update(@PathVariable Integer id, @RequestBody Challenge challengeData){
        Optional<Challenge> challenge = challengeService.update(id, challengeData);

        if(challenge.isPresent()){
            return ResponseEntity.ok(challenge.get());
        } else{
            return ResponseEntity.notFound().build();
        }
    }

    @PatchMapping("/{id}/progress")
    public ResponseEntity<Challenge> updateProgress(@PathVariable Integer id,@RequestBody Integer progressData){
        Optional<Challenge> challenge = challengeService.updateProgress(id, progressData);

        if(challenge.isPresent()){
            return ResponseEntity.ok(challenge.get());
        } else{
            return ResponseEntity.notFound().build();
        }
    }
}
