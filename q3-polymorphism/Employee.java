// Name: Emmanuella Esinam Tegah
// Student ID: 22445170 
// Question 3: Polymorphism

public class Employee {
    private String name;
    private int StaffId;
    private double MonthlySalary;

    public Employee(String name, int StaffId, double MonthlySalary) {
        this.name = name;
        this.StaffId = StaffId;
        this.MonthlySalary = MonthlySalary;
    }

    public String getName(){
        return name;
    }

    public int getStaffId(){
        return StaffId;
    }

    public double calculatePay(){
        return MonthlySalary;
    }

    public String getRole(){
        return "Salaried";
    }
}