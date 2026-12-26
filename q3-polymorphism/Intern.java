// Michael Asante
// Student ID: 22479834
// Question 3: Polymorphism

public class Intern extends Employee {
    public Intern(String name, String staffId) {
        super(name, staffId, 1200.0);   // fixed stipend of GHS 1200
    }

    @Override
    public String getRole() {
        return "Intern";
    }
}