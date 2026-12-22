// package dcit201-assignment1-java-22445170.q2-inheritance.java;

public class Vehicle {
    private final String registrationNumber;
    private final int capacity;
    protected double baseFare;
    private static final double RATE_PER_KM = 1.50;

    public Vehicle(String registrationNumber, int capacity, double baseFare) {
        if (registrationNumber == null || registrationNumber.isEmpty()) {
            throw new IllegalArgumentException("Registration number cannot be null or empty");
        }
        if (capacity <= 0) {
            throw new IllegalArgumentException("Capacity must be greater than zero");
        }
        if (baseFare < 0) {
            throw new IllegalArgumentException("Base fare cannot be negative");
        }
        this.registrationNumber = registrationNumber;
        this.capacity = capacity;
        this.baseFare = baseFare;
    }

    public double calculateFare(double distance) {
        if (distance < 0) {
            throw new IllegalArgumentException("Distance cannot be negative");
        }
        return baseFare + (RATE_PER_KM * distance);
    }

    public String getDetails(){
        return "Reg: " + registrationNumber + "| Capacity: " + capacity;
    }
}
 public class Trotro extends Vehicle{
    
 }