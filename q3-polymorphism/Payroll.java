// Esther Ewurama Cobbinah | Student ID: 22481183 | Question 3
import java.util.Locale;

public class Payroll {
    public static double totalPayroll(Employee[] staff) {
        if (staff == null) {
            throw new IllegalArgumentException("Staff array cannot be null.");
        }

        double total = 0.0;
        for (Employee employee : staff) {
            if (employee == null) {
                throw new IllegalArgumentException("Staff array cannot contain null.");
            }
            total += employee.calculatePay();
        }
        return total;
    }

    public static double calculateBonus(Employee employee) {
        return calculateBonus(employee, 10.0);
    }

    public static double calculateBonus(Employee employee, double percent) {
        if (employee == null) {
            throw new IllegalArgumentException("Employee cannot be null.");
        }
        if (percent < 0.0 || Double.isNaN(percent) || Double.isInfinite(percent)) {
            throw new IllegalArgumentException("Bonus percentage must be non-negative.");
        }
        return employee.calculatePay() * percent / 100.0;
    }

    public static String describe(Employee employee) {
        if (employee == null) {
            throw new IllegalArgumentException("Employee cannot be null.");
        }
        if (employee instanceof HourlyEmployee hourlyEmployee) {
            return String.format(Locale.US, "%s worked %.1f hours.",
                    employee.getName(), hourlyEmployee.getHoursWorked());
        }
        if (employee instanceof CommissionEmployee commissionEmployee) {
            return String.format(Locale.US, "%s recorded GHS %.2f in sales.",
                    employee.getName(), commissionEmployee.getSalesTotal());
        }
        return String.format(Locale.US, "%s is on a fixed amount of GHS %.2f.",
                employee.getName(), employee.calculatePay());
    }
}
