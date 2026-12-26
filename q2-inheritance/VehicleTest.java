// Michael Asante
// Student ID: 22479834
// Question 2: Inheritance

public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] vehicles = {
            new Trotro("GR-1111-24", 15, 5.0, "Circle - Madina"),
            new Taxi("GR-2222-24", 10.0, true),
            new IntercityBus("GR-3333-24", 45, 20.0, "VIP Express"),
            new VipBus("GR-4444-24", 30, 25.0, "Luxury Line", true)
        };

        for (Vehicle v : vehicles) {
            System.out.println(v.getDetails());
            System.out.printf("Fare for 20 km: GHS %.2f%n%n", v.calculateFare(20));
        }
    }
}