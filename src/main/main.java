package main;

import config.config;
import java.util.Scanner;
import java.util.List;
import java.util.Map;

public class main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        config db = new config();

        db.connectDB();
        String resp;
        int action;

        do {
            System.out.println("\n---WELCOME TO STRAY TO STAY DOG RESCUE AND ADOPTION SYSTEM---");
            System.out.println("--Main Menu--");
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. Exit");
            System.out.print("Enter Action: ");
            action = sc.nextInt();

            switch (action) {

                case 1:
                System.out.print("Enter User Name: ");
                String name = sc.next();
                System.out.print("Enter Email: ");
                String email = sc.next();

           while (true) {
                String qry = "SELECT * FROM u_table WHERE u_email = ?";
                List<Map<String, Object>> result = db.fetchRecords(qry, email);

            if (result.isEmpty()) {
            break;
        } else {
               System.out.print("Email already exists, Enter another Email: ");
               email = sc.next();
        }
    }

               System.out.print("Enter user Type (1 - Admin / 2 - Adopter / 3 - Rescuer): ");
               int type = sc.nextInt();
           while (type > 3 || type < 1) {
               System.out.print("Invalid. Choose 1, 2, or 3 only: ");
               type = sc.nextInt();
    }

               String tp = "";
               if (type == 1) {
               tp = "Admin";
            } else if (type == 2) {
               tp = "Adopter";
            } else {
               tp = "Rescuer";
    }

               System.out.print("Enter Password: ");
               String pass = sc.next();

               String sql = "INSERT INTO u_table(u_name, u_email, u_type, u_status, u_pass) VALUES (?, ?, ?, ?, ?)";
               db.addRecord(sql, name, email, tp, "Pending", pass);
               System.out.println("Registration Successful! Please wait for Admin approval.");

    
            if (tp.equalsIgnoreCase("Adopter")) {
               System.out.println("Redirecting to Adopter Menu...");
               Adopter adopter = new Adopter();
               adopter.adopterMenu();
    }
    
            if (tp.equalsIgnoreCase("Rescuer")) {
               System.out.println("Redirecting to Rescuer Menu...");
               Rescuer rescuer = new Rescuer();
               rescuer.rescuerMenu();
    }
    break;

                case 2:
                    System.out.print("Enter Email Address: ");
                    String eadd = sc.next();
                    System.out.print("Enter Password: ");
                    String password = sc.next();

                    
                    String qry = "SELECT * FROM u_table WHERE u_email = ? AND u_pass = ?";
                    List<Map<String, Object>> result = db.fetchRecords(qry, eadd, password);

                    if (result.isEmpty()) {
                        System.out.println("Invalid Credentials.");
                    } else {
                        Map<String, Object> user = result.get(0);
                        String stat = user.get("u_status").toString();
                        String typeLogin = user.get("u_type").toString();

                        if (stat.equalsIgnoreCase("Pending")) {
                            System.out.println("Account is Pending, Contact the Admin.");
                        } else {
                            System.out.println("Login Successfully as " + typeLogin);

                         
                            if (typeLogin.equalsIgnoreCase("Adopter")) {
                                Adopter adopter = new Adopter();
                                adopter.adopterMenu();
                            }
                            if (typeLogin.equalsIgnoreCase("Admin")) {
                                Admin admin = new Admin();
                                admin.adminMenu();
                            }
                           
                            if (typeLogin.equalsIgnoreCase("Rescuer")) {
                                Rescuer rescuer = new Rescuer();
                                rescuer.rescuerMenu();
                            }
                        }
                    }
                    break;

                case 3:
                    System.out.println("Thank you for using the system!");
                    System.exit(0);
                    break;

                default:
                    System.out.println("Invalid action. Please try again.");
            }

            System.out.print("Continue? (y/n): ");
            resp = sc.next();
        } while (resp.equalsIgnoreCase("y"));

        System.out.println("Thank You!");
        sc.close();
    }
}
