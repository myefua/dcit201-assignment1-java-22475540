//Name: Priscilla Efua Nkrumah
//Student ID: 22475540
//Question 3: Polymorphism
public class Payroll {
    // static so that i can call Payroll.totalPayroll(staff) in a direct way 
public static double totalPayroll(Employee[] staff) {
        double total = 0.0;
    for (int i = 0; i < staff.length; i++) {
        if (staff[i] != null) {
                total = total + staff[i].calculatePay();
        }
    }
        return total;
}
    // the default 10 pervent bonus
public static double calculateBonus(Employee e) {
        return e.calculatePay() * 0.10;
    }
    // now going to make a custom bonus 
public static double calculateBonus(Employee e, double percent) {
        return e.calculatePay() * (percent / 100.0);
    }
    // instanceof + cast
public static String describe(Employee e) {
        if (e instanceof HourlyEmployee) {
            HourlyEmployee h = (HourlyEmployee) e;
            return h.getName() + " worked " + h.getHoursWorked() + " hours.";
        }
        if (e instanceof CommissionEmployee) {
            CommissionEmployee c = (CommissionEmployee) e;
            return c.getName() + " made GHS " + c.getSalesAmount() + " in sales.";
        }
        return e.getName() + " is on a fixed amount.";
}
}