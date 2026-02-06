package com.demo.FinDemy.service;


import com.demo.FinDemy.beans.Trainer;
import com.demo.FinDemy.exceptions.TrainerNotFound;
import com.demo.FinDemy.repository.TrainerRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TrainerServiceImpl implements TrainerService{
    private final TrainerRepository trainerRepository;
    public TrainerServiceImpl(TrainerRepository trainerRepository) {
        this.trainerRepository = trainerRepository;
    }

    @Override
    public List<Trainer> getAllTrainers() {
        return trainerRepository.findAll();
    }

    @Override
    public Trainer getTrainerById(int tid) {
        Optional<Trainer> ob = trainerRepository.findById(tid); //Avoid NullPointerException
        return ob.orElseThrow(()->new TrainerNotFound("Trainer not found with id: " + tid));
    }

    @Override
    public void addTrainer(Trainer trainer) {
        trainerRepository.save(trainer);
    }

    @Override
    public void updateTrainer(Trainer trainer) {
        Trainer t = trainerRepository.findById(trainer.getTid()) //Avoid NullPointerException
        .orElseThrow(()->new TrainerNotFound("Trainer not found with id: " + trainer.getTid()));

        t.setTname(trainer.getTname());
        t.setExperience(trainer.getExperience());
        trainerRepository.save(t);
    }

    @Override
    public void removeById(int tid) {
        trainerRepository.deleteById(tid);
    }




}
