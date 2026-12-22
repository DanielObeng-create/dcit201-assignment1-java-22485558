public class Payroll {
    public static double totalPayroll(Employee[] staff) {
        double total = 0.0;
        for (Employee employee : staff) {
            total += employee.calculatePay();
        }
        return total;
    }

    // Compile-time polymorphism: method overloading.
    public static double calculateBonus(Employee employee) {
        return calculateBonus(employee, 10.0);
    }

    public static double calculateBonus(Employee employee, double percent) {
        return employee.calculatePay() * percent / 100.0;
    }

    public static String describe(Employee employee) {
        // Pattern matching for instanceof requires Java 16 or newer (Java 17 recommended).
        if (employee instanceof HourlyEmployee hourly) {
            return employee.getName() + " worked " + hourly.getHoursWorked() + " hours.";
        } else if (employee instanceof CommissionEmployee commission) {
            return employee.getName() + " made sales of GHS "
                    + String.format("%.2f", commission.getSalesTotal()) + ".";
        } else if (employee instanceof Intern) {
            return employee.getName() + " is on a fixed stipend.";
        } else {
            return employee.getName() + " is on a fixed monthly salary.";
        }
    }
}
