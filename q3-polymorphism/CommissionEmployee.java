//Name: Priscilla Efua Nkrumah
//Student ID: 22475540
//Question 3: Polymorphism

public class CommissionEmployee extends Employee {
    private double salesAmount;
    private double commissionRate; // something like 0.40 for 40%

public CommissionEmployee(String staffId, String name, double baseSalary, double salesAmount, double commissionRate) {
        super(staffId, name, baseSalary);
        this.salesAmount = salesAmount;
        this.commissionRate = commissionRate;
 }
public double getSalesAmount() {
        return salesAmount;
}
//nothing much to comment on here

 @Override
    public double calculatePay() {
        return super.calculatePay() + (salesAmount * commissionRate);
 }
@Override
    public String getRole() {
        return "Commission";
    }
}