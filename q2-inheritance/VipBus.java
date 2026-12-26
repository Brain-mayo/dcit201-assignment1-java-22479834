// Michael Asante
// Student ID: 22479834
// Question 2: Inheritance

public class VipBus extends IntercityBus {
    private boolean hasWifi;

    public VipBus(String registrationNumber, int capacity, double baseFare,
                  String company, boolean hasWifi) {
        super(registrationNumber, capacity, baseFare, company);
        this.hasWifi = hasWifi;
    }

    @Override
    public double calculateFare(double km) {
        // VIP is 1.5 times the normal intercity fare
        return super.calculateFare(km) * 1.5;
    }

    @Override
    public String getDetails() {
        String wifi = hasWifi ? "Yes" : "No";
        return super.getDetails() + " | Wi-Fi: " + wifi;
    }
}