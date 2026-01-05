package workshop9.question3;

/**
 * Write a description of class CurrentAccount here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class CurrentAccount extends BankAccount {
    private double overdraftLimit;

    public CurrentAccount(int accountNumber, String accountholderName, double balance, double overdraftLimit) {
        super(accountNumber, accountholderName, balance);
        this.overdraftLimit = overdraftLimit;
    }

    public boolean withdraw(double amount) {
        if (amount <= balance + overdraftLimit) {
            balance -= amount;
            System.out.println("Withdrawn: Rs. " + amount);
            return true;
        } else {
            System.out.println("Withdrawal failed: Exceeds overdraft limit!");
            return false;
        }
    }
}
