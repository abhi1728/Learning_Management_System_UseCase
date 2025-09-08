package com.learning_management.entity;

public class Trainee {
    private int traineeId;
    private String name;
    private int batchId;   // Foreign Key to Batch

    // Getters and setters for trainee
    public int getTraineeId() { return traineeId; }
    public void setTraineeId(int traineeId) { this.traineeId = traineeId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getBatchId() { return batchId; }
    public void setBatchId(int batchId) { this.batchId = batchId; }
}
