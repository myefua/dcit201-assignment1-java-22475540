//Name: Priscilla Efua Nkrumah
//Student ID: 22475540
//Question 3: Polymorphism

public class Employee {
    //this is the base class
    private String name;
    private String staffId;
    private double monthlySalary;


public Employee(String staffId, String name, double monthlySalary) {
        this.staffId = staffId;
        this.name = name;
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
        // putting this so i can getRole() and calculatePay() 
        return staffId + "|" + name + "|" + getRole() + " GHS " + calculatePay();
}
}