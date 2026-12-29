// Esther Ewurama Cobbinah 
// Student ID: 22481183 
// Question 3
public class CommissionEmployee extends Employee {
    private final double salesTotal;
    private final double commissionRate;

    public CommissionEmployee(String name, String staffId, double baseSalary,
                              double salesTotal, double commissionRate) {
        super(name, staffId, baseSalary);
        if (salesTotal < 0.0 || Double.isNaN(salesTotal) || Double.isInfinite(salesTotal)) {
            throw new IllegalArgumentException("Sales total must be a non-negative number.");
        }
        if (commissionRate < 0.0 || Double.isNaN(commissionRate)
                || Double.isInfinite(commissionRate)) {
            throw new IllegalArgumentException("Commission rate must be a non-negative number.");
        }
        this.salesTotal = salesTotal;
        this.commissionRate = commissionRate;
    }

    public double getSalesTotal() {
        return salesTotal;
    }

    @Override
    public double calculatePay() {
        return super.calculatePay() + salesTotal * commissionRate;
    }

    @Override
    public String getRole() {
        return "Commission";
    }
}
