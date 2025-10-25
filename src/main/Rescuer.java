package main;

import config.config;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class Rescuer {
    private Scanner sc = new Scanner(System.in);
    private config db = new config();

    public void rescuerMenu() {
        int choice;

        do {
            System.out.println("\n===== RESCUER MENU =====");
            System.out.println("1. Add New Rescued Dog");
            System.out.println("2. View All Dogs");
            System.out.println("3. Update Dog Status");
            System.out.println("4. Logout");
            System.out.print("Enter your choice: ");
            
            while (!sc.hasNextInt()) {
                System.out.print("Invalid input. Enter a number (1-4): ");
                sc.next();
            }
            choice = sc.nextInt();
            sc.nextLine(); 

            switch (choice) {

                case 1:
                    System.out.println("\n[Rescuer] Adding a rescued dog...");
                    String gender;
                while (true) {
                    System.out.print("Enter Dog Gender (Male/Female): ");
                    gender = sc.nextLine().trim();
                if (gender.equalsIgnoreCase("Male") || gender.equalsIgnoreCase("Female")) {
                break;
               } else {
                    System.out.println("Invalid input! Please enter 'Male' or 'Female' only.");
                        }
                    }

                    String breed;
                while (true) {
                    System.out.print("Enter Dog Breed: ");
                    breed = sc.nextLine().trim();
                if (breed.matches("[a-zA-Z ]+")) {
                break;
               } else {
                    System.out.println("Invalid input! Breed should contain letters only.");
                        }
                    }

                int age;
                while (true) {
                    System.out.print("Enter Dog Age (in years): ");
                    String ageInput = sc.nextLine().trim();
                if (ageInput.matches("\\d+")) {
                    age = Integer.parseInt(ageInput);
                break;
               } else {
                    System.out.println("Invalid input! Age should be a number.");
                        }
                    }

                    String health;
               while (true) {
                    System.out.print("Enter Health Status (Healthy/Sick/Injured): ");
                    health = sc.nextLine().trim();
                if (health.equalsIgnoreCase("Healthy") || health.equalsIgnoreCase("Sick") || health.equalsIgnoreCase("Injured")) {
                break;
               } else {
                    System.out.println("Invalid input! Choose from Healthy, Sick, or Injured.");
                        }
                    }

                    String rescueDate;
                while (true) {
                    System.out.print("Enter Rescue Date (YYYY-MM-DD): ");
                    rescueDate = sc.nextLine().trim();
                if (rescueDate.matches("\\d{4}-\\d{2}-\\d{2}")) {
                break;
               } else {
                    System.out.println("Invalid date format! Use YYYY-MM-DD.");
                        }
                    }

                    String location;
                while (true) {
                    System.out.print("Enter Location Found: ");
                    location = sc.nextLine().trim();
                if (!location.isEmpty()) {
                break;
               } else {
                    System.out.println("Location cannot be empty.");
                        }
                    }

                    String sql = "INSERT INTO dog_tbl (d_gender, d_breed, d_age, d_health_status, d_rescue_date, d_location_found, d_status) VALUES (?, ?, ?, ?, ?, ?, 'Available')";
                    db.addRecord(sql, gender, breed, age, health, rescueDate, location);

                    System.out.println("\n✅ Dog successfully added to the rescue list!");
                    break;

                case 2:
                    System.out.println("\n[Rescuer] Viewing all dogs...");
                    String qry = "SELECT * FROM dog_tbl";
                    List<Map<String, Object>> dogs = db.fetchRecords(qry);

                    if (dogs.isEmpty()) {
                    System.out.println("No dogs found in the database.");
                    } else {
                        for (Map<String, Object> dog : dogs) {
                            System.out.println("--------------------------------");
                            System.out.println("Dog ID: " + dog.get("d_id"));
                            System.out.println("Gender: " + dog.get("d_gender"));
                            System.out.println("Breed: " + dog.get("d_breed"));
                            System.out.println("Age: " + dog.get("d_age"));
                            System.out.println("Health: " + dog.get("d_health"));
                            System.out.println("Rescue Date: " + dog.get("d_rescuedate"));
                            System.out.println("Location: " + dog.get("d_location"));
                            System.out.println("Status: " + dog.get("d_status"));
                            System.out.println("--------------------------------");
                        }
                    }
                    break;

                case 3:
                    System.out.println("\n[Rescuer] Updating dog status...");
                    System.out.print("Enter Dog ID to update: ");
                    while (!sc.hasNextInt()) {
                    System.out.print("Invalid input. Enter a valid Dog ID: ");
                        sc.next();
                    }
                    int dogId = sc.nextInt();
                    sc.nextLine(); // consume leftover newline

                    System.out.print("Enter new status (Available/Adopted/Pending): ");
                    String newStatus = sc.nextLine().trim();

                    String updateQry = "UPDATE dog_tbl SET d_status = ? WHERE d_id = ?";
                    db.updateRecord(updateQry, newStatus, dogId);

                    System.out.println("Dog ID " + dogId + " status has been updated to " + newStatus + ".");
                    break;

                case 4:
                    System.out.println("Logging out... Returning to main menu.");
                    break;

                default:
                    System.out.println("Invalid choice. Please enter a number between 1 and 4.");
            }

        } while (choice != 4);
    }
}
