package workshop8;

public class Employee {
    private double basicSalary;

    public Employee(double basicSalary) {
        this.basicSalary = basicSalary;
    }

    public double calculateGrossSalary() {
        double bonus = basicSalary * 0.20;
        return basicSalary + bonus;
    }

    public double getBasicSalary() {
        return basicSalary;
    }
}
