// Michael Asante
// Student ID: 22479834
// Question 3: Polymorphism

public class HourlyEmployee extends Employee {
    private double hourlyRate;
    private double hoursWorked;

    public HourlyEmployee(String name, String staffId, double hourlyRate, double hoursWorked) {
        super(name, staffId, 0.0);   // no fixed monthly salary
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    public double getHoursWorked() {
        return hoursWorked;
    }

    @Override
    public double calculatePay() {
        if (hoursWorked <= 160) {
            return hoursWorked * hourlyRate;
        } else {
            // first 160 hours normal rate, extra hours at 1.5x
            double regularPay = 160 * hourlyRate;
            double overtimePay = (hoursWorked - 160) * hourlyRate * 1.5;
            return regularPay + overtimePay;
        }
    }

    @Override
    public String getRole() {
        return "Hourly";
    }
}