// Esther Ewurama Cobbinah 
// Student ID: 22481183 
// Question 2
public class Vehicle {
    public static final double RATE_PER_KM = 1.50;

    private final String registrationNumber;
    private final int capacity;
    protected double baseFare;

    public Vehicle(String registrationNumber, int capacity, double baseFare) {
        if (registrationNumber == null || registrationNumber.trim().isEmpty()) {
            throw new IllegalArgumentException("Registration number cannot be empty.");
        }
        if (capacity <= 0) {
            throw new IllegalArgumentException("Capacity must be greater than zero.");
        }
        if (baseFare < 0.0 || Double.isNaN(baseFare) || Double.isInfinite(baseFare)) {
            throw new IllegalArgumentException("Base fare must be a non-negative number.");
        }
        this.registrationNumber = registrationNumber;
        this.capacity = capacity;
        this.baseFare = baseFare;
    }

    public final String getRegistrationNumber() {
        return registrationNumber;
    }

    public int getCapacity() {
        return capacity;
    }

    public double calculateFare(double km) {
        validateDistance(km);
        return baseFare + RATE_PER_KM * km;
    }

    public String getDetails() {
        return "Reg: " + registrationNumber + " | Capacity: " + capacity;
    }

    protected final void validateDistance(double km) {
        if (km < 0.0 || Double.isNaN(km) || Double.isInfinite(km)) {
            throw new IllegalArgumentException("Distance must be a non-negative number.");
        }
    }
}