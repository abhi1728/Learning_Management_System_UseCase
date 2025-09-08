package com.learning_management.entity;

public class Submission {
    private int submissionId;
    private int assignmentId;
    private int traineeId;
    private String status;

    // Getters and setters for submission
    public int getSubmissionId() { return submissionId; }
    public void setSubmissionId(int submissionId) { this.submissionId = submissionId; }

    public int getAssignmentId() { return assignmentId; }
    public void setAssignmentId(int assignmentId) { this.assignmentId = assignmentId; }

    public int getTraineeId() { return traineeId; }
    public void setTraineeId(int traineeId) { this.traineeId = traineeId; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
