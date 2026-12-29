// Esther Ewurama Cobbinah 
// Student ID: 22481183 
// Question 2
public class IntercityBus extends Vehicle {
    private final String company;

    public IntercityBus(String registrationNumber, int capacity, double baseFare, String company) {
        super(registrationNumber, capacity, baseFare);
        if (company == null || company.trim().isEmpty()) {
            throw new IllegalArgumentException("Company cannot be empty.");
        }
        this.company = company;
    }

    public String getCompany() {
        return company;
    }

    @Override
    public String getDetails() {
        return super.getDetails() + " | Company: " + company;
    }
}