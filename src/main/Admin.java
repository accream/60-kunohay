
 package main;

import config.config;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class Admin {
    private Scanner scanner = new Scanner(System.in);
    private config db = new config();

    public void adminMenu() {
        int choice;

        do {
            System.out.println("\n===== ADMIN MENU =====");
            System.out.println("1. View Pending User Registrations");
            System.out.println("2. Approve User Registration");
            System.out.println("3. View Pending Adoptions");
            System.out.println("4. Approve Adoption Request");
            System.out.println("5. Logout");
            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("\n[Admin] Viewing all pending user registrations...");
                    String qry = "SELECT * FROM u_table WHERE u_status = 'Pending'";
                    List<Map<String, Object>> users = db.fetchRecords(qry);

                    if (users.isEmpty()) {
                        System.out.println("No pending users found.");
                    } else {
                        for (Map<String, Object> user : users) {
                            System.out.println("ID: " + user.get("u_id"));
                            System.out.println("Name: " + user.get("u_name"));
                            System.out.println("Email: " + user.get("u_email"));
                            System.out.println("Type: " + user.get("u_type"));
                            System.out.println("Status: " + user.get("u_status"));
                            System.out.println("--------------------------------");
                        }
                    }
                    break;

                case 2:
                    System.out.print("\nEnter User ID to approve: ");
                    int userId = scanner.nextInt();

                    String update = "UPDATE u_table SET u_status = 'Approved' WHERE u_id = ?";
                    db.updateRecord(update, userId);

                    System.out.println("User ID " + userId + " has been approved successfully!");
                    break;

                case 3:
                    System.out.println("\n[Admin] Viewing all pending adoptions...");
                    String qry1 = "SELECT * FROM adoption_table WHERE adoption_status = 'Pending'";
                    List<Map<String, Object>> adoptions = db.fetchRecords(qry1);

                    if (adoptions.isEmpty()) {
                        System.out.println("No pending adoptions found.");
                    } else {
                        for (Map<String, Object> adoption : adoptions) {
                            System.out.println("--------------------------------");
                            System.out.println("Adoption ID: " + adoption.get("adoption_id"));
                            System.out.println("Adopter Name: " + adoption.get("adopter_name"));
                            System.out.println("Dog Name: " + adoption.get("dog_name"));
                            System.out.println("Status: " + adoption.get("adoption_status"));
                            System.out.println("--------------------------------");
                        }
                    }
                    break;

                case 4:
                    System.out.print("\nEnter Adoption ID to approve: ");
                    int adoptionId = scanner.nextInt();

                    String update1 = "UPDATE adoption_table SET adoption_status = 'Approved' WHERE adoption_id = ?";
                    db.updateRecord(update1, adoptionId);

                    System.out.println("Adoption ID " + adoptionId + " has been approved successfully!");
                    break;

                case 5:
                    System.out.println("Logging out... Returning to main menu.");
                    break;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }

        } while (choice != 5);
    }
}


