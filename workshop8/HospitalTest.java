package workshop8;

public class HospitalTest {
    public static void main(String[] args) {
        Patient patient1 = new Patient("John Smith", 45, 5, 2000.00);
        Patient patient2 = new Patient("Mary Johnson", 32, 10, 2500.00);
        Patient patient3 = new Patient("Robert Brown", 67, 8, 1800.00);
        
        System.out.println("=== Hospital Billing System ===");
        System.out.println();
        
        System.out.println("=== Patient 1 (Short stay - No discount) ===");
        patient1.displayPatientDetails();
        System.out.println();
        
        System.out.println("=== Patient 2 (Long stay - 10% discount) ===");
        patient2.displayPatientDetails();
        System.out.println();
        
        System.out.println("=== Patient 3 (Long stay - 10% discount) ===");
        patient3.displayPatientDetails();
        System.out.println();
        
        System.out.println("=== Testing Days Admitted Update ===");
        System.out.println("Original days for Patient 1: " + patient1.getDaysAdmitted());
        patient1.setDaysAdmitted(12);
        System.out.println("Updated days for Patient 1: " + patient1.getDaysAdmitted());
        System.out.println("New bill for Patient 1:");
        patient1.displayPatientDetails();
        System.out.println();
        
        System.out.println("=== Summary of All Patients ===");
        System.out.println(patient1.getPatientName() + ": " + patient1.calculateTotalBill());
        System.out.println(patient2.getPatientName() + ": " + patient2.calculateTotalBill());
        System.out.println(patient3.getPatientName() + ": " + patient3.calculateTotalBill());
    }
}
