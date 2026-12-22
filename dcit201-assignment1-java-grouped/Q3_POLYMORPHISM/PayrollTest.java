public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = {
            new Employee("Akosua Addo", "ST001", 5000.00),
            new HourlyEmployee("Yaw Asare", "ST002", 25.00, 175),
            new CommissionEmployee("Kofi Owusu", "ST003", 3000.00, 20000.00, 0.05),
            new Intern("Esi Tetteh", "ST004")
        };

        for (Employee employee : staff) {
            System.out.println(employee);
        }

        System.out.printf("%nTotal payroll: GHS %.2f%n", Payroll.totalPayroll(staff));
        System.out.printf("10%% bonus for %s: GHS %.2f%n",
                staff[0].getName(), Payroll.calculateBonus(staff[0]));
        System.out.printf("15%% bonus for %s: GHS %.2f%n",
                staff[0].getName(), Payroll.calculateBonus(staff[0], 15.0));

        System.out.println("\nDescriptions:");
        for (Employee employee : staff) {
            System.out.println(Payroll.describe(employee));
        }
    }
}
