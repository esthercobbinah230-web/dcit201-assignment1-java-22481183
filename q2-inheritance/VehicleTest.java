// Esther Ewurama Cobbinah |
// Student ID: 22481183 
// Question 2
import java.util.Locale;

public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] vehicles = {
            new Trotro("GR-1234-24", 15, 3.0, "Madina to Accra"),
            new Taxi("GR-5678-24", 10.0, true),
            new IntercityBus("GR-2468-24", 50, 25.0, "STC"),
            new VipBus("GR-1357-24", 40, 40.0, "VIP Jeoun", true)
        };

        for (Vehicle vehicle : vehicles) {
            System.out.println(vehicle.getDetails());
            System.out.printf(Locale.US, "Fare for 20 km: GHS %.2f%n",
                    vehicle.calculateFare(20.0));
        }
    }
}