package workshop8;

public class Atm {
    public static void main(String[] args) {
        BankAccount account = new BankAccount("123456789", 10000.00, "Sampurna Odari");
        
        System.out.println("=== ATM Banking System ===");
        System.out.println("Account Holder: " + account.getName());
        System.out.println("Account Number: " + account.getAccountNumber());
        System.out.println("Initial Balance: " + account.getBalance());
        System.out.println();
        
        System.out.println("=== Testing Deposit ===");
        account.deposit(5000.00);
        System.out.println("Balance after deposit: " + account.getBalance());
        System.out.println();
        
        System.out.println("=== Testing Withdrawal ===");
        boolean success = account.withdraw(3000.00);
        System.out.println("Withdrawal successful: " + success);
        System.out.println("Balance after withdrawal: " + account.getBalance());
        System.out.println();
        
        System.out.println("=== Testing Failed Withdrawal ===");
        boolean failed = account.withdraw(15000.00);
        System.out.println("Withdrawal successful: " + failed);
        System.out.println("Balance after failed withdrawal: " + account.getBalance());
        System.out.println();
        
        System.out.println("=== Final Account Information ===");
        System.out.println("Final Balance: " + account.getBalance());
    }
}
