package workshop8;

public class Student {
    private int id;
    private String name;
    private String address;
    private long phoneNumber;
    private static String collegeName;

    public Student(int id, String name, String address, long phoneNumber, String collegeName) {
        this.id = id;
        this.name = name;
        this.address = address;
        this.phoneNumber = phoneNumber;
        Student.collegeName = collegeName;
    }

    public void displayInfo() {
        System.out.println("Student Information:");
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Address: " + address);
        System.out.println("Phone Number: " + phoneNumber);
        System.out.println("College Name: " + collegeName);
    }
}
