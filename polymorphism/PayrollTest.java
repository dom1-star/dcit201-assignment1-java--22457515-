//Dominic Kwabena Afum-Asifu
//2245751
// Q3
public class PayrollTest {

    public static void main(String[] args) {

        Employee emp1 = new Employee("John", "ST001", 5000);

        Employee emp2 = new HourlyEmployee(
                "Mary", "ST002", 25, 180);

        Employee emp3 = new CommissionEmployee(
                "Peter", "ST003", 3000, 20000, 0.05);

        Employee emp4 = new Intern("Sarah", "ST004");

        Employee[] staff = {emp1, emp2, emp3, emp4};

        System.out.println("===== STAFF PAYROLL =====");

        for (Employee e : staff) {
            System.out.println(e);
        }

        System.out.println("\nTotal Payroll: GHS "
                + Payroll.totalPayroll(staff));

        System.out.println("\n===== BONUS =====");

        System.out.println("10% Bonus for John: GHS "
                + Payroll.calculateBonus(emp1));

        System.out.println("20% Bonus for John: GHS "
                + Payroll.calculateBonus(emp1, 20));

        System.out.println("\n===== EMPLOYEE DESCRIPTIONS =====");

        for (Employee e : staff) {
            System.out.println(Payroll.describe(e));
        }
    }
}
