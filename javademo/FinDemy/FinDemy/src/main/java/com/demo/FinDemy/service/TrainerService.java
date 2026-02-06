package com.demo.FinDemy.service;

import com.demo.FinDemy.beans.Trainer;

import java.util.List;

public interface TrainerService {
    List<Trainer> getAllTrainers();

    Trainer getTrainerById(int tid);

    void addTrainer(Trainer trainer);

    void updateTrainer(Trainer trainer);

    void removeById(int tid);
}
