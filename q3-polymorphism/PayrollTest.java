// Michael Asante
// Student ID: 22479834
// Question 3: Polymorphism

public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = {
            new Employee("Ama Mensah", "S001", 4500.0),
            new HourlyEmployee("Kwame Boateng", "H002", 25.0, 180),
            new CommissionEmployee("Esi Owusu", "C003", 2000.0, 15000.0, 0.08),
            new Intern("Kofi Asante", "I004")
        };

        System.out.println("=== Staff List ===");
        for (Employee e : staff) {
            System.out.println(e);
        }

        System.out.printf("%nTotal payroll: GHS %.2f%n", Payroll.totalPayroll(staff));

        System.out.println("\n=== Bonuses for Kwame ===");
        System.out.printf("10%% bonus: GHS %.2f%n", Payroll.calculateBonus(staff[1]));
        System.out.printf("15%% bonus: GHS %.2f%n", Payroll.calculateBonus(staff[1], 15));

        System.out.println("\n=== Descriptions ===");
        for (Employee e : staff) {
            System.out.println(Payroll.describe(e));
        }
    }
}