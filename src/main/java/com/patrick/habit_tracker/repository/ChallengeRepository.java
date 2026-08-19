package com.patrick.habit_tracker.repository;

import com.patrick.habit_tracker.model.Challenge;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ChallengeRepository extends JpaRepository<Challenge, Integer> {
}
