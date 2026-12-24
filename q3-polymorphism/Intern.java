// Name: Emmanuella Esinam Tegah
// Student ID: 22445170 
// Question 3: Polymorphism

public class Intern extends Employee{
    private double hourlyRate;

    public Intern(String name, String staffId, double hourlyRate){
        super(name, staffId, 0.0);
        this.hourlyRate = hourlyRate;
    }    
}
