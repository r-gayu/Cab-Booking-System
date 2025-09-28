package cab;

import java.util.*;

public class CabBookingService {
 private Map<Integer, User> users = new HashMap<>();
 private Map<Integer, Cab> cabs = new HashMap<>();
 private int bookingIdCounter = 1;

 // Register new user
 public void registerUser(int id, String name, String phone) {
     users.put(id, new User(id, name, phone));
     System.out.println("User registered: " + name);
 }

 // Add a cab
 public void addCab(int id, String driverName, double location) {
     cabs.put(id, new Cab(id, driverName, location));
     System.out.println("Cab added: " + driverName);
 }

 // Book a cab
 public void bookCab(int userId, double pickup, double drop) {
     User user = users.get(userId);
     if (user == null) {
         System.out.println("User not found!");
         return;
     }

     // Find nearest available cab
     Cab nearestCab = null;
     double minDist = Double.MAX_VALUE;

     for (Cab cab : cabs.values()) {
         if (cab.isAvailable()) {
             double distance = Math.abs(cab.getLocation() - pickup);
             if (distance < minDist) {
                 minDist = distance;
                 nearestCab = cab;
             }
         }
     }

     if (nearestCab == null) {
         System.out.println("⚠ No cabs available right now.");
     } else {
         nearestCab.setAvailable(false);
         nearestCab.setLocation(drop); // move cab to drop location
         double fare = calculateFare(pickup, drop);
         System.out.println("Booking Confirmed!");
         System.out.println("Booking ID: " + bookingIdCounter++);
         System.out.println("User: " + user.getName());
         System.out.println("Driver: " + nearestCab.getDriverName());
         System.out.println("Pickup: " + pickup + " → Drop: " + drop);
         System.out.println("Fare: ₹" + fare);
     }
 }

 private double calculateFare(double pickup, double drop) {
     return 50 + Math.abs(drop - pickup) * 10; // base fare + distance * rate
 }
}

