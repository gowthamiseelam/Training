package com.demo.FinDemy.controller;


import com.demo.FinDemy.beans.Course;
import com.demo.FinDemy.beans.Trainer;
import com.demo.FinDemy.service.TrainerService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/trainer")
public class TrainerController {

    private final TrainerService trainerService;

    public TrainerController(TrainerService trainerService) {
        this.trainerService = trainerService;
    }

    @GetMapping("/trainers")
    public ResponseEntity<List<Trainer>> getTrainers() {
        List<Trainer> trainers=trainerService.getAllTrainers();
        return ResponseEntity.ok(trainers);
    }

    @GetMapping("/trainers/{tid}")
    public ResponseEntity<Trainer> getTrainerById(@PathVariable int tid){
        // Implementation for updating a trainer would go here
        Trainer trainer= trainerService.getTrainerById(tid);
        return ResponseEntity.ok(trainer);
    }

    @PostMapping("/trainers")
    public ResponseEntity<String> createCourse(@RequestBody Trainer trainer) {
        trainerService.addTrainer(trainer);
        return ResponseEntity.status(201).body("Trainer created successfully");

    }

    @PutMapping
    public ResponseEntity<String> updateTrainer(@PathVariable int tid, @RequestBody Trainer trainer){
        // Implementation for updating a trainer would go here
        trainerService.updateTrainer(trainer);
        return ResponseEntity.status(201).body("Trainer updated successfully");
    }

    @DeleteMapping("/trainers/{tid}")
    public ResponseEntity<String> deleteTrainer(@PathVariable int tid) {
        // Implementation for deleting a trainer would go here
        trainerService.removeById(tid);
        return ResponseEntity.status(200).body("Trainer deleted successfully " + tid);
    }

}

