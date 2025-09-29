package in.sp.bnk;

public class SavingsAccount extends BankAccount {
    private double interestRate;

    public SavingsAccount(String accountNumber, String holderName, double balance, double interestRate) {
        super(accountNumber, holderName, balance);
        this.interestRate = interestRate;
    }

    // Method overriding – runtime polymorphism
    @Override
    public void withdraw(double amount) {
        if (balance - amount < 500) { // minimum balance rule
            System.out.println("Cannot withdraw, minimum balance of 500 required.");
        } else {
            super.withdraw(amount);
        }
    }

    public void addInterest() {
        double interest = balance * interestRate / 100;
        balance += interest;
        System.out.println("Interest added: " + interest);
    }
}
