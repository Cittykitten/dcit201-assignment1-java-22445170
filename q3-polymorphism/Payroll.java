// Name: Emmanuella Esinam Tegah
// Student ID: 22445170 
// Question 3: Polymorphism

public class Payroll {
    public static double totalPayroll(Employee[] staff) {
        double total = 0.0;
        if (staff == null) {
            return total;
        }
        for (Employee e : staff) {
            if (e != null) {
                total += e.calculatePay();
            }
        }
        return total;
    }

    public static double calculateBonus(Employee e) {
        return e.calculatePay() * 0.10;
    }

    public static double calculateBonus(Employee e, double percent) {
        return e.calculatePay() * (percent / 100.0);
    }

    public static String describe(Employee e) {
        if (e instanceof HourlyEmployee h) {
            return String.format("%s worked %.1f hours.", h.getName(), h.getHoursWorked());
        }
        if (e instanceof CommissionEmployee c) {
            return String.format("%s sold GHS %.2f in total sales.", c.getName(), c.getSalesTotal());
        }
        return String.format("%s is on a fixed amount (GHS %.2f).", e.getName(), e.calculatePay());
    }
} 