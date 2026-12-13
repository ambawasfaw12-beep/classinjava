class BankAccount {
    private String owner;
    private double balance;

    BankAccount(String owner, long balance) {
        this.owner = owner;
        this.balance = balance;
    }

    public double deposit(double amount) {
        if (amount <= 0) {
            return 0;
        }
        balance += amount;
        return balance;
    }

    public boolean withdraw(long amount) {
        long minBalance = 100;

        if (balance < minBalance || amount <= 0 || balance < amount || balance - amount < minBalance) {
            return false;
        }
        balance -= amount;
        return true;

    }

    public double getBalance() {
        return balance;
    }

    @Override
    public String toString() {

        return "Account of " + owner + " With Balance " + balance;
    }
}

public class Ihhereitance {

    public static void main(String[] args) {
        BankAccount abebe = new BankAccount("abebe", 20);
        SavingAccount almaz = new SavingAccount("almaz", 100, 5.0 / 100);

        almaz.addInterest();
        System.out.println(abebe);
        System.out.println(almaz);

    }
}