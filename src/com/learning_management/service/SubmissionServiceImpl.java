package com.learning_management.service;

import java.util.List;
import com.learning_management.dao.SubmissionDAO;
import com.learning_management.dao.SubmissionDAOImpl;

public class SubmissionServiceImpl implements SubmissionService {

    private SubmissionDAO submissionDAO = new SubmissionDAOImpl();

    @Override
    public List<String> fetchSubmissionDetails(int batchId) {
        return submissionDAO.getSubmissionDetailsByBatch(batchId);
    }
}
