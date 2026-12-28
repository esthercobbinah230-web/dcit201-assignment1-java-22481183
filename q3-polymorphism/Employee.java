// Esther Ewurama Cobbinah | Student ID: 22481183 | Question 3
import java.util.Locale;

public class Employee {
    private final String name;
    private final String staffId;
    private final double monthlySalary;

    public Employee(String name, String staffId, double monthlySalary) {
        if (name == null || staffId == null) {
            throw new IllegalArgumentException("Name and staff ID are required.");
        }
        if (monthlySalary < 0.0 || Double.isNaN(monthlySalary)
                || Double.isInfinite(monthlySalary)) {
            throw new IllegalArgumentException("Salary must be a non-negative number.");
        }
        this.name = name;
        this.staffId = staffId;
        this.monthlySalary = monthlySalary;
    }

    public String getName() {
        return name;
    }

    public String getStaffId() {
        return staffId;
    }

    public double calculatePay() {
        return monthlySalary;
    }

    public String getRole() {
        return "Salaried";
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "ID: %s | Name: %s | Role: %s | Pay: GHS %.2f",
                getStaffId(), getName(), getRole(), calculatePay());
    }
}
