package workshop8;

public class Patient {
    private String patientName;
    private int age;
    private int daysAdmitted;
    private double dailyCharge;

    public Patient(String patientName, int age, int daysAdmitted, double dailyCharge) {
        this.patientName = patientName;
        this.age = age;
        this.daysAdmitted = daysAdmitted;
        this.dailyCharge = dailyCharge;
    }

    public int getDaysAdmitted() {
        return daysAdmitted;
    }

    public void setDaysAdmitted(int daysAdmitted) {
        if (daysAdmitted >= 0) {
            this.daysAdmitted = daysAdmitted;
        } else {
            System.out.println("Days admitted cannot be negative");
        }
    }

    public double calculateTotalBill() {
        double totalBill = daysAdmitted * dailyCharge;
        
        if (daysAdmitted > 7) {
            double discount = totalBill * 0.10;
            totalBill = totalBill - discount;
        }
        
        return totalBill;
    }

    public void displayPatientDetails() {
        System.out.println("=== Patient Details ===");
        System.out.println("Patient Name: " + patientName);
        System.out.println("Age: " + age);
        System.out.println("Days Admitted: " + daysAdmitted);
        System.out.println("Daily Charge: " + dailyCharge);
        System.out.println("Total Bill: " + calculateTotalBill());
        
        if (daysAdmitted > 7) {
            System.out.println("(10% discount applied for long stay)");
        }
    }

    public String getPatientName() {
        return patientName;
    }

    public int getAge() {
        return age;
    }

    public double getDailyCharge() {
        return dailyCharge;
    }
}
