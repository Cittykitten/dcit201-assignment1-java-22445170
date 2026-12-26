// Name: Emmanuella Esinam Tegah 
// Student ID: 22445170 
// Question 2: Inheritance

public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] fleet = {
            new Trotro("GT-1024-24", 15, 3.00, "Circle - Legon"),
            new Taxi("GW-5512-23", 10.00, true),
            new IntercityBus("GR-8821-24", 49, 25.00, "STC"),
            new VipBus("GC-3390-25", 40, 30.00, "VIP Jeoun", true)
        };

        double distanceKm = 20.0;
        for (Vehicle v : fleet) {
            System.out.printf("%s | Fare (%.0f km): GHS %.2f%n",
                    v.getDetails(), distanceKm, v.calculateFare(distanceKm));
        }

        // Failure case checks
        try {
            new Trotro("GT-0000-24", 15, 3.00, "Legon - Madina");
            // Invalid distance check
            fleet[0].calculateFare(-5.0);
        } catch (IllegalArgumentException ex) {
            System.out.println("Caught invalid input: " + ex.getMessage());
        }
    }
}