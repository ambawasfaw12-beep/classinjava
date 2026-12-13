public class SavingAccount extends BankAccount {
    private double interestRate;

    SavingAccount(String owner, long balance, double interestPercent) {
        super(owner, balance);
        interestRate = interestPercent;
    }

    public double addInterest() {
        double balance = super.getBalance();
        double interestAmount = balance *interestRate;
        super.deposit(interestAmount);
        return 1;
    }

    @Override
    public String toString() {
        return super.toString() + " new balance";
    }
}
