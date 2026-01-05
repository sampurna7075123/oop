package workshop9.question2;

/**
 * Write a description of class ContractEmployee here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class ContractEmployee extends Employee {
    private int workingDays;

    public ContractEmployee(int employeeId, String name, double basicSalary, int workingDays) {
        super(employeeId, name, basicSalary);
        this.workingDays = workingDays;
    }

    @Override
    public void displayEmployee() {
        super.displayEmployee();
        System.out.println("Working Days: " + workingDays);
    }

    public double calculateTotalSalary() {
        return basicSalary * workingDays;
    }
}
