package workshop8;

public class ShoppingApp {
    public static void main(String[] args) {
        ShoppingCart cart = new ShoppingCart("Laptop", 50000.00, 2);
        
        System.out.println("=== Shopping Application Demo ===");
        System.out.println();
        
        cart.displayCart();
        System.out.println();
        
        System.out.println("=== Testing Getter/Setter for Quantity ===");
        System.out.println("Current Quantity: " + cart.getQuantity());
        cart.setQuantity(3);
        System.out.println("Updated Quantity: " + cart.getQuantity());
        System.out.println();
        
        System.out.println("=== Testing Calculate Total ===");
        double total = cart.calculateTotal();
        System.out.println("Total Price: " + total);
        System.out.println();
        
        System.out.println("=== Testing Festival Discount ===");
        double discountPercent = 15.0;
        double discountedTotal = cart.calculateDiscountedTotal(discountPercent);
        System.out.println("Discount: " + discountPercent + "%");
        System.out.println("Discounted Total: " + discountedTotal);
        System.out.println("You Saved: " + (total - discountedTotal));
        System.out.println();
        
        System.out.println("=== Final Cart Summary ===");
        cart.displayCart();
        System.out.println("Festival Offer Price (15% discount): " + discountedTotal);
    }
}
