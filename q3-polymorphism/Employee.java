// Name: Emmanuella Esinam Tegah
// Student ID: 22445170 
// Question 3: Polymorphism

public class Employee {
    private String name;
    private int staffId;
    private double monthlySalary;

    public Employee(String name, int staffId, double monthlySalary) {
        this.name = name;
        this.staffId = staffId;
        this.monthlySalary = monthlySalary;
    }

    public String getName(){
        return name;
    }

    public int getStaffId(){
        return staffId;
    }

    public double calculatePay(){
        return monthlySalary;
    }

    public String getRole(){
        return "Salaried";
    }

    @Override
    public String toString() {
        return "Employee{" +
                "name='" + name + '\'' +
                ", staffId=" + staffId +
                ", monthlySalary=" + monthlySalary +
                '}';
    }
}