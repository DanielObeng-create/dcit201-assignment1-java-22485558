// Name: DANIEL OBENG BOATENG
// Student ID: 22485558
// Question 3

public class Payroll {
    public static double totalPayroll(Employee[] staff) {
        double total = 0;
        for (Employee e : staff) {
            total = total + e.calculatePay();
        }
        return total;
    }

    // Overloading: same method name, different parameters
    public static double calculateBonus(Employee e) {
        return calculateBonus(e, 10);
    }

    public static double calculateBonus(Employee e, double percent) {
        return e.calculatePay() * percent / 100;
    }

    public static String describe(Employee e) {
        // "e instanceof HourlyEmployee h" checks the type and creates h in one step
        if (e instanceof HourlyEmployee h) {
            return h.getName() + " worked " + h.getHoursWorked() + " hours";
        } else if (e instanceof CommissionEmployee c) {
            return c.getName() + " sold GHS " + String.format("%.2f", c.getSalesTotal());
        }
        return e.getName() + " is on a fixed amount";
    }
}
