package cab;

import java.util.Scanner;

public class Main {
 public static void main(String[] args) {
     CabBookingService service = new CabBookingService();
     Scanner sc = new Scanner(System.in);

     // Seed data
     service.registerUser(1, "Alice", "9876543210");
     service.registerUser(2, "Bob", "8765432109");
     service.addCab(101, "Ramesh", 5);
     service.addCab(102, "Suresh", 12);
     service.addCab(103, "Mahesh", 8);

     System.out.println("=== Welcome to Java Cab Booking System ===");

     while (true) {
         System.out.println("\n1. Book a Cab\n2. Exit");
         int choice = sc.nextInt();
         if (choice == 1) {
             System.out.print("Enter User ID: ");
             int userId = sc.nextInt();
             System.out.print("Enter Pickup Location (numeric): ");
             double pickup = sc.nextDouble();
             System.out.print("Enter Drop Location (numeric): ");
             double drop = sc.nextDouble();

             service.bookCab(userId, pickup, drop);
         } else {
             System.out.println("Exiting... Thank you!");
             break;
         }
     }
     sc.close();
 }
}

