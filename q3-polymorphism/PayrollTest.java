//Name: Priscilla Efua Nkrumah
//Student ID: 22475540
//Question 3: Polymorphism

public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = new Employee[] {
            new Employee("E001", "Efua Nkrumah", 5500.0),
            new HourlyEmployee("P002", "Isabella Bondzie", 35.0, 170.0),
            new CommissionEmployee("N003", "Lilian Afum", 1500.0, 10000.0, 0.08),
            new Intern("B004", "Shedrack Owusu")
        };

        System.out.println("My staff's payslips:");
        for (int i = 0; i < staff.length; i++) {
            System.out.println(staff[i]);
        }

        System.out.println("The total payroll in GHS " + Payroll.totalPayroll(staff));

        Employee sample = staff[0];
        System.out.println("Good job...10% bonus for " + sample.getName() + ": GHS " + Payroll.calculateBonus(sample));
        System.out.println("Even betterr...20% bonus for " + sample.getName() + ": GHS " + Payroll.calculateBonus(sample, 20.0));

        System.out.println("The descriptions:");
        for (int i = 0; i < staff.length; i++) {
            System.out.println(Payroll.describe(staff[i]));
        }
    }
}