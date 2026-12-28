// Esther Ewurama Cobbinah | Student ID: 22481183 | Question 3
import java.util.Locale;

public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = {
            new Employee("Ama Mensah", "ST001", 5000.0),
            new HourlyEmployee("Kofi Asare", "ST002", 25.0, 170.0),
            new CommissionEmployee("Abena Owusu", "ST003", 2000.0, 15000.0, 0.10),
            new Intern("Kwame Boateng", "ST004")
        };

        for (Employee employee : staff) {
            System.out.println(employee);
        }

        System.out.printf(Locale.US, "Total payroll: GHS %.2f%n", Payroll.totalPayroll(staff));
        System.out.printf(Locale.US, "Default bonus for Abena: GHS %.2f%n",
                Payroll.calculateBonus(staff[2]));
        System.out.printf(Locale.US, "15%% bonus for Abena: GHS %.2f%n",
                Payroll.calculateBonus(staff[2], 15.0));

        for (Employee employee : staff) {
            System.out.println(Payroll.describe(employee));
        }
    }
}
