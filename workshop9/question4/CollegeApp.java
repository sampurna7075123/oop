package workshop9.question4;

/**
 * Write a description of class CollegeApp here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class CollegeApp {
    public static void main(String[] args) {
        Teacher teacher = new Teacher(1, "Ramesh", 40000, "Maths", 20000);
        Staff staff = new Staff(2, "Suresh", 25000, 160, 200);

        System.out.println("College Name: " + Person.collegeName);
        System.out.println("\n--- Teacher Details ---");
        System.out.println("Annual Salary: Rs. " + teacher.calculateAnnualSalary());

        System.out.println("\n--- Staff Details ---");
        System.out.println("Salary: Rs. " + staff.calculateSalary());
    }
}
