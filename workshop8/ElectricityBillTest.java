package workshop8;

public class ElectricityBillTest {
    public static void main(String[] args) {
        ElectricityBill bill1 = new ElectricityBill("Ramesh Kumar", 85);
        ElectricityBill bill2 = new ElectricityBill("Sita Devi", 150);
        
        System.out.println("=== Electricity Billing System ===");
        System.out.println();
        
        System.out.println("=== Bill 1 (Within 100 units) ===");
        bill1.displayBill();
        System.out.println();
        
        System.out.println("=== Bill 2 (Above 100 units) ===");
        bill2.displayBill();
        System.out.println();
        
        System.out.println("=== Testing Units Update ===");
        System.out.println("Original units for Bill 1: " + bill1.getUnitsConsumed());
        bill1.setUnitsConsumed(120);
        System.out.println("Updated units for Bill 1: " + bill1.getUnitsConsumed());
        System.out.println("New bill amount:");
        bill1.displayBill();
        System.out.println();
        
        System.out.println("=== Testing Invalid Units ===");
        bill1.setUnitsConsumed(-10);
        System.out.println("Units after invalid attempt: " + bill1.getUnitsConsumed());
    }
}
