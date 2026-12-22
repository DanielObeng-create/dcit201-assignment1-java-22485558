// Name: DANIEL OBENG BOATENG
// Student ID: 22485558
// Question 3

public class Intern extends Employee {
    public Intern(String name, String staffId) {
        super(name, staffId, 1200); // fixed stipend of GHS 1,200
    }

    @Override
    public String getRole() {
        return "Intern";
    }
}
