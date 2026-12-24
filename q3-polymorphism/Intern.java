// Name: Emmanuella Esinam Tegah
// Student ID: 22445170 
// Question 3: Polymorphism

public class Intern extends Employee{
    private double hourlyRate;
    private double hoursWorked;

    public Intern(String name, String staffId, double hourlyRate, double hoursWorked) {
        super(name, staffId, 1200.0);
        if (hourlyRate < 0 || hoursWorked < 0){
            throw new IllegalArgumentException("Hourly rate and hours worked cannot be negative");
        }
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    public double getHourlyRate() {
        return hourlyRate;
    }

    public double getHoursWorked() {
        return hoursWorked;
    }

    @Override
    public String getRole(){
        return "Intern";
    }
}
