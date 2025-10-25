package main;

import config.config;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class Adopter {
    private Scanner scanner = new Scanner(System.in);
    private config db = new config();

    public void adopterMenu() {
        int choice;

        do {
            System.out.println("\n===== ADOPTER MENU =====");
            System.out.println("1. View Available Dogs");
            System.out.println("2. Adopt a Dog");
            System.out.println("3. Pay Adoption Fee");
            System.out.println("4. Logout");
            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();

            switch (choice) {

                case 1:
                    System.out.println("\n[Adopter] Viewing all available dogs...");
                    String qry1 = "SELECT * FROM dog_table WHERE dog_status = 'Available'";
                    List<Map<String, Object>> dogs = db.fetchRecords(qry1);

                    if (dogs.isEmpty()) {
                        System.out.println("No available dogs found.");
                    } else {
                        for (Map<String, Object> dog : dogs) {
                            System.out.println("--------------------------------");
                            System.out.println("Dog ID: " + dog.get("dog_id"));
                            System.out.println("Dog Name: " + dog.get("dog_name"));
                            System.out.println("Breed: " + dog.get("dog_breed"));
                            System.out.println("Age: " + dog.get("dog_age"));
                            System.out.println("Status: " + dog.get("dog_status"));
                            System.out.println("--------------------------------");
                        }
                    }
                    break;

                case 2:
                    System.out.println("\n[Adopter] Adopting a dog...");
                    System.out.print("Enter Dog ID to adopt: ");
                    int dogId = scanner.nextInt();

                    String checkQry = "SELECT * FROM dog_table WHERE dog_id = ? AND dog_status = 'Available'";
                    List<Map<String, Object>> result1 = db.fetchRecords(checkQry, dogId);

                    if (result1.isEmpty()) {
                        System.out.println("Dog not found or not available for adoption.");
                    } else {
                        System.out.print("Enter your name for the adoption record: ");
                        String adopterName = scanner.next();

                        String insertQry = "INSERT INTO adoption_table (dog_id, adopter_name, adoption_status) VALUES (?, ?, ?)";
                        db.addRecord(insertQry, dogId, adopterName, "Pending");

                        String updateDog = "UPDATE dog_table SET dog_status = 'Pending' WHERE dog_id = ?";
                        db.updateRecord(updateDog, dogId);

                        System.out.println("Adoption request submitted successfully! Please wait for admin approval.");
                    }
                    break;

                case 3:
                    System.out.println("\n[Adopter] Paying adoption fee...");
                    System.out.print("Enter Adoption ID: ");
                    int adoptionId = scanner.nextInt();

                    String qry2 = "SELECT * FROM adoption_table WHERE adoption_id = ? AND adoption_status = 'Approved'";
                    List<Map<String, Object>> result2 = db.fetchRecords(qry2, adoptionId);

                    if (result2.isEmpty()) {
                        System.out.println("Adoption not approved or invalid Adoption ID.");
                    } else {
                        System.out.println("Adoption ID verified. Proceeding with payment...");
                        System.out.print("Enter payment amount (₱): ");
                        double amount = scanner.nextDouble();

                        String payQry = "INSERT INTO payment_table (adoption_id, amount, payment_status) VALUES (?, ?, ?)";
                        db.addRecord(payQry, adoptionId, amount, "Paid");

                        System.out.println("Payment successful! Thank you for completing your adoption.");
                    }
                    break;

                case 4:
                    System.out.println("Logging out... Thank you for visiting!");
                    break;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }

        } while (choice != 4);
    }
}
