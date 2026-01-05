package workshop9.question2;

/**
 * Write a description of class PermanentEmployee here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class PermanentEmployee extends Employee {
    private double hra;
    private double da;

    public PermanentEmployee(int employeeId, String name, double basicSalary, double hra, double da) {
        super(employeeId, name, basicSalary);
        this.hra = hra;
        this.da = da;
    }

    @Override
    public void displayEmployee() {
        super.displayEmployee();
        System.out.println("HRA: Rs. " + hra);
        System.out.println("DA: Rs. " + da);
    }

    public double calculateTotalSalary() {
        double bonus = calculateBonus();
        return basicSalary + hra + da + bonus;
    }
}
