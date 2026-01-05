package workshop9.question3;

/**
 * Write a description of class SavingAccount here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class SavingAccount extends BankAccount {
    private double interestRate;

    public SavingAccount(int accountNumber, String accountholderName, double balance, double interestRate) {
        super(accountNumber, accountholderName, balance);
        this.interestRate = interestRate;
    }

    public double calculateInterest() {
        return super.getBalance() * interestRate / 100;
    }
}
