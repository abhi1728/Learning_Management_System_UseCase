package com.learning_management.utility;

import java.util.Scanner;
import com.learning_management.service.SubmissionService;
import com.learning_management.service.SubmissionServiceImpl;

public class Learning_Management_Utility {
    public static void main(String[] args) {
        SubmissionService service = new SubmissionServiceImpl();
        Scanner scanner = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n===== Learning Management System =====");
            System.out.println("1. View Submission Details by Batch ID");
            System.out.println("2. Exit");
            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("\nEnter Batch ID: ");
                    int batchId = scanner.nextInt();

                    System.out.println("\nSubmission Details for Batch " + batchId + ":");
                    //execute the fetchSubmissionDetails so that it calls the getSubmissionDetailsByBatch to get the required table as result
                    var results = service.fetchSubmissionDetails(batchId);

                    if (results.isEmpty()) {
                        System.out.println("No submissions found for Batch ID " + batchId);
                    } else {
                        results.forEach(System.out::println);
                    }
                    break;

                case 2:
                    break;

                default:
                    System.out.println("Invalid choice");
            }

        } while (choice != 2);

        scanner.close();
    }
}
