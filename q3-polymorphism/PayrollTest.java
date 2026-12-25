// Name: Emmanuella Esinam Tegah
// Student ID: 22445170 
// Question 3: Polymorphism

public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = {
            new Employee("Ama Mensah", "STF-001", 4500.0),
            new HourlyEmployee("Kwame Boateng", "STF-002", 30.0, 175.0),
            new CommissionEmployee("Efua Darko", "STF-003", 2000.0, 15000.0, 0.08),
            new Intern("Kofi Owusu", "STF-004")
        };

        for (Employee e : staff) {
            System.out.println(e);
            System.out.println("  -> " + Payroll.describe(e));
        }

        System.out.printf("Total Payroll: GHS %.2f%n", Payroll.totalPayroll(staff));

        Employee sample = staff[0];
        System.out.printf("Bonus (10%%) for %s: GHS %.2f%n",
                sample.getName(), Payroll.calculateBonus(sample));
        System.out.printf("Bonus (15%%) for %s: GHS %.2f%n",
                sample.getName(), Payroll.calculateBonus(sample, 15.0));

        // Failure case check
        try {
            new HourlyEmployee("Bad Hours", "STF-999", 25.0, -3.0);
        } catch (IllegalArgumentException ex) {
            System.out.println("Caught invalid hourly input: " + ex.getMessage());
        }
    }
}