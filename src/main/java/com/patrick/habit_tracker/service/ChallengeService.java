package com.patrick.habit_tracker.service;

import com.patrick.habit_tracker.model.Challenge;
import com.patrick.habit_tracker.repository.ChallengeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class ChallengeService {
    @Autowired
    private ChallengeRepository challengeRepository;

    public List<Challenge> findAll(){
        return challengeRepository.findAll();
    }

    public Challenge save(Challenge challenge){
        challenge.setCreatedAt(LocalDate.now());
        return challengeRepository.save(challenge);
    }

    public Optional<Challenge> findById(Integer id){
        return challengeRepository.findById(id);
    }

    public boolean deleteById(Integer id){
        if(challengeRepository.existsById(id)){
            challengeRepository.deleteById(id);
            return true;
        } else{
            return false;
        }
    }

    public Optional<Challenge> update(Integer id, Challenge challengeData){
        Optional<Challenge> existing = challengeRepository.findById(id);

        if(existing.isPresent()){
            Challenge challenge = existing.get();

            challenge.setTitle(challengeData.getTitle());
            challenge.setDescription(challengeData.getDescription());
            challenge.setGoal(challengeData.getGoal());
            challenge.setDeadline(challengeData.getDeadline());
            challenge.setProgress(challengeData.getProgress());
            challenge.setStatusChallenge(challengeData.getStatusChallenge());

            return Optional.of(challengeRepository.save(challenge));
        } else{
            return Optional.empty();
        }
    }

    public Optional<Challenge> updateProgress(Integer id, Integer progressData){
        Optional<Challenge> existing = challengeRepository.findById(id);

        if(existing.isPresent()){
            Challenge challenge = existing.get();

            challenge.setProgress(progressData);

            return Optional.of(challengeRepository.save(challenge));
        } else{
            return Optional.empty();
        }
    }
}
