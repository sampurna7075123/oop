package workshop8;

public class EmployeeTest {
    public static void main(String[] args) {
        Employee emp1 = new Employee(50000.00);
        
        System.out.println("Employee Salary Information:");
        System.out.println("Basic Salary: NPR" + emp1.getBasicSalary());
        System.out.println("Gross Salary (with 20% bonus): $" + emp1.calculateGrossSalary());
    }
}
