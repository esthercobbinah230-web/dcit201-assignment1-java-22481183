// Esther Ewurama Cobbinah | Student ID: 22481183 | Question 3
public class HourlyEmployee extends Employee {
    private final double hourlyRate;
    private final double hoursWorked;

    public HourlyEmployee(String name, String staffId, double hourlyRate, double hoursWorked) {
        super(name, staffId, 0.0);
        if (hourlyRate < 0.0 || Double.isNaN(hourlyRate) || Double.isInfinite(hourlyRate)) {
            throw new IllegalArgumentException("Hourly rate must be a non-negative number.");
        }
        if (hoursWorked < 0.0 || Double.isNaN(hoursWorked) || Double.isInfinite(hoursWorked)) {
            throw new IllegalArgumentException("Hours worked must be a non-negative number.");
        }
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    public double getHoursWorked() {
        return hoursWorked;
    }

    @Override
    public double calculatePay() {
        double regularHours = Math.min(hoursWorked, 160.0);
        double overtimeHours = Math.max(hoursWorked - 160.0, 0.0);
        return regularHours * hourlyRate + overtimeHours * hourlyRate * 1.5;
    }

    @Override
    public String getRole() {
        return "Hourly";
    }
}
