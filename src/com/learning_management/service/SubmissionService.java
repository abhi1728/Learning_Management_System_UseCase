package com.learning_management.service;

import java.util.List;

public interface SubmissionService {
    List<String> fetchSubmissionDetails(int batchId);
}
