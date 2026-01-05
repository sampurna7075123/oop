package workshop8;

public class ElectricityBill {
    private String consumerName;
    private int unitsConsumed;

    public ElectricityBill(String consumerName, int unitsConsumed) {
        this.consumerName = consumerName;
        this.unitsConsumed = unitsConsumed;
    }

    public int getUnitsConsumed() {
        return unitsConsumed;
    }

    public void setUnitsConsumed(int unitsConsumed) {
        if (unitsConsumed >= 0) {
            this.unitsConsumed = unitsConsumed;
        } else {
            System.out.println("Units consumed cannot be negative");
        }
    }

    public double calculateBill() {
        double billAmount = 0;
        
        if (unitsConsumed <= 100) {
            billAmount = unitsConsumed * 5;
        } else {
            billAmount = 100 * 5 + (unitsConsumed - 100) * 8;
        }
        
        return billAmount;
    }

    public String getConsumerName() {
        return consumerName;
    }

    public void displayBill() {
        System.out.println("=== Electricity Bill ===");
        System.out.println("Consumer Name: " + consumerName);
        System.out.println("Units Consumed: " + unitsConsumed);
        System.out.println("Bill Amount: ₹" + calculateBill());
    }
}
