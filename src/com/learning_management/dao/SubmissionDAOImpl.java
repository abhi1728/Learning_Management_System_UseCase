package com.learning_management.dao;

import java.sql.*;
import java.util.*;
import com.learning_management.dbconnection.DBConnection;

public class SubmissionDAOImpl implements SubmissionDAO {

    @Override
    public List<String> getSubmissionDetailsByBatch(int batchId) {
        List<String> details = new ArrayList<>();

        String query = "SELECT t.name AS traineeName, b.batch_name AS batchName, " +
                       "       a.title AS assignmentTitle, s.status, s.updated_at, s.updated_by " +
                       "FROM submission s " +
                       "JOIN trainee t ON s.trainee_id = t.trainee_id " +
                       "JOIN batch b ON t.batch_id = b.batch_id " +
                       "JOIN assignment a ON s.assignment_id = a.assignment_id " +
                       "WHERE b.batch_id = ? " +
                       "ORDER BY t.name, s.updated_at";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {

            ps.setInt(1, batchId);
            ResultSet rs = ps.executeQuery();

            Map<String, List<String[]>> traineeMap = new LinkedHashMap<>();
            String batchName = null;

            while (rs.next()) {
                String trainee = rs.getString("traineeName");
                batchName = rs.getString("batchName");

                String[] rowData = {
                    rs.getString("assignmentTitle"),
                    rs.getString("status"),
                    rs.getString("updated_at"),
                    rs.getString("updated_by")
                };

                traineeMap.computeIfAbsent(trainee, k -> new ArrayList<>()).add(rowData);
            }

            if (batchName != null) {
                details.add("\nBatch: " + batchName);
                details.add(String.format("%-20s %-30s %-12s %-20s %-12s",
                                          "Trainee", "Assignment", "Status", "Updated at", "Updated by"));
                details.add("---------------------------------------------------------------------------------------------------");
            }

            for (Map.Entry<String, List<String[]>> entry : traineeMap.entrySet()) {
                String trainee = entry.getKey();
                List<String[]> submissions = entry.getValue();

                for (int i = 0; i < submissions.size(); i++) {
                    String[] row = submissions.get(i);

                    if (i == 0) {
                        details.add(String.format("%-20s %-30s %-12s %-20s %-12s",
                                                  trainee, row[0], row[1], row[2], row[3]));
                    } else {
                        details.add(String.format("%-20s %-30s %-12s %-20s %-12s",
                                                  "", row[0], row[1], row[2], row[3]));
                    }
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return details;
    }
}
