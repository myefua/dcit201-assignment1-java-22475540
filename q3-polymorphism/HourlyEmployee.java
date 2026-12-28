//Name: Priscilla Efua Nkrumah
//Student ID: 22475540
//Question 3: Polymorphism
public class HourlyEmployee extends Employee {
    private double hourlyRate;
    private double hoursWorked;
// this if for the avg hourly worker that has 1.5x pay after more than 160hrs
public HourlyEmployee(String staffId, String name, double hourlyRate, double hoursWorked) {
        super(staffId, name, 0.0);
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
 }
public double getHoursWorked() {
        return hoursWorked;
    }


@Override
public double calculatePay() {
        // rememberrrr, extra hours get 1.5x
        if (hoursWorked <= 160) {
            return hoursWorked * hourlyRate;
     }
        double normalPay = 160 * hourlyRate;
        double overtimePay = (hoursWorked - 160) * hourlyRate * 1.5;
        return normalPay + overtimePay;
    }
 @Override
    public String getRole() {
        return "Hourly";
 }
}