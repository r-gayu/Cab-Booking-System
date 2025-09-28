package cab;

public class Cab {
 private int id;
 private String driverName;
 private boolean available;
 private double location; // simple numeric location for demo

 public Cab(int id, String driverName, double location) {
     this.id = id;
     this.driverName = driverName;
     this.location = location;
     this.available = true;
 }

 public int getId() { return id; }
 public String getDriverName() { return driverName; }
 public boolean isAvailable() { return available; }
 public void setAvailable(boolean available) { this.available = available; }
 public double getLocation() { return location; }
 public void setLocation(double location) { this.location = location; }

 @Override
 public String toString() {
     return "Cab{" + "id=" + id + ", driverName='" + driverName + '\'' +
             ", location=" + location + ", available=" + available + '}';
 }
}

