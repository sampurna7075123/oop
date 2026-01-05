package workshop9.question2;

/**
 * Write a description of class Payroll here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Payroll {
    public static void main(String[] args) {
        PermanentEmployee pe = new PermanentEmployee(1, "Sita", 30000, 8000, 5000);
        ContractEmployee ce = new ContractEmployee(2, "Ram", 1000, 22);

        System.out.println("--- Permanent Employee Details ---");
        pe.displayEmployee();
        System.out.println("Total Salary: Rs. " + pe.calculateTotalSalary());

        System.out.println("\n--- Contract Employee Details ---");
        ce.displayEmployee();
        System.out.println("Total Salary: Rs. " + ce.calculateTotalSalary());
    }
}
