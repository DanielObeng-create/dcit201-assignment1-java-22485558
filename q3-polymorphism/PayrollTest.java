// Name: DANIEL OBENG BOATENG
// Student ID: 22485558
// Question 3

public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = {
            new Employee("Akua Owusu", "E001", 4000),
            new HourlyEmployee("Yaw Asante", "E002", 20, 170),
            new CommissionEmployee("Efua Arthur", "E003", 2000, 15000, 0.05),
            new Intern("Kwame Addo", "E004")
        };

        for (Employee e : staff) {
            System.out.println(e); // println calls toString()
        }

        System.out.println("Total payroll: GHS " + String.format("%.2f", Payroll.totalPayroll(staff)));
        System.out.println("Bonus (10%): GHS " + String.format("%.2f", Payroll.calculateBonus(staff[0])));
        System.out.println("Bonus (15%): GHS " + String.format("%.2f", Payroll.calculateBonus(staff[0], 15)));

        for (Employee e : staff) {
            System.out.println(Payroll.describe(e));
        }
    }
}
