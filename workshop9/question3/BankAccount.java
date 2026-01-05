package workshop9.question3;

/**
 * Write a description of class BankAccount here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class BankAccount {
    protected int accountNumber;
    protected String accountholderName;
    protected double balance;

    public BankAccount(int accountNumber, String accountholderName, double balance) {
        this.accountNumber = accountNumber;
        this.accountholderName = accountholderName;
        this.balance = balance;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited: Rs. " + amount);
        }
    }

    public double getBalance() {
        return balance;
    }
}
