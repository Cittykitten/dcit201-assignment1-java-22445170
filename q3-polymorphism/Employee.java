// Name: Emmanuella Esinam Tegah
// Student ID: 22445170 
// Question 3: Polymorphism

public class Employee {
    private String name;
    private String staffId;
    private double monthlySalary;

public Employee(String name, String staffId, double monthlySalary) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name cannot be null or blank");
        }
        if (staffId == null || staffId.isBlank()) {
            throw new IllegalArgumentException("Staff ID cannot be null or blank");
        }
        if (monthlySalary < 0) {
            throw new IllegalArgumentException("Monthly salary cannot be negative");
        }
        this.name = name;
        this.staffId = staffId;
        this.monthlySalary = monthlySalary;
    }

    public String getName() {
        return name;
    }

    public String getStaffId() {
        return staffId;
    }

    public double calculatePay() {
        return monthlySalary;
    }

    public String getRole() {
        return "Salaried";
    }

    @Override
    public String toString() {
        return String.format("[%s] %s | Role: %s | Pay: GHS %.2f",
                staffId, name, getRole(), calculatePay());
    }
}