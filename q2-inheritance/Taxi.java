// Michael Asante
// Student ID: 22479834
// Question 2: Inheritance

public class Taxi extends Vehicle {
    private boolean airConditioned;

    public Taxi(String reg, double baseFare, boolean airConditioned) {
        super(reg, 4, baseFare);   // taxis always have capacity of 4
        this.airConditioned = airConditioned;
    }

    @Override
    public double calculateFare(double km) {
        double fare = super.calculateFare(km);
        if (airConditioned) {
            fare = fare * 1.20;   // 20% extra for A/C
        }
        return fare;
    }

    @Override
    public String getDetails() {
        String ac = airConditioned ? "Yes" : "No";
        return super.getDetails() + " | A/C: " + ac;
    }
}