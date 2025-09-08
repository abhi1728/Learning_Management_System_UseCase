package com.learning_management.dao;

import java.util.List;
import com.learning_management.entity.Submission;

//returns a list of submission details of trainees by batch
public interface SubmissionDAO {
    List<String> getSubmissionDetailsByBatch(int batchId);
}
