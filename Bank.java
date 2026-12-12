class BankAccount {
    private final String owner;
    private long balance;

    public BankAccount(String owner) {
        this.owner = owner;
    }

    public boolean deposit(long amount) {
        if (amount <= 0) {
            return false;
        }
        balance += amount;
        return true;
    }

    public boolean withdraw(long amount) {
        if (balance > 100) {

            if (amount > balance) {
                return false;
            } else if (amount <= 0) {
                return false;
            } else if (balance - amount < 100) {
                return false;
            }
            balance -= amount;
            return true;
        }

        return false;
    }

    public long getBalance() {
        return balance;
    }

    public String getOwner() {
        return owner;
    }

    public String toString() {
        long realBalance = balance / 100;
        long santim = balance % 100;
        String santimText;
        if (santim < 10) {
            santimText = "0" + santim;
        } else {
            santimText = "" + santim;
        }

        String outPut = (owner + " " + realBalance + "." + santimText + " birr");
        return outPut;
    }
}

public class Bank {

    public static void main(String[] args) {
        BankAccount bankAccount = new BankAccount("yoseph");
        bankAccount.deposit(15000);
        bankAccount.withdraw(5000);
        boolean flsey = bankAccount.withdraw(9999);
        System.out.println(flsey);
        String result = bankAccount.toString();
        System.out.println(result);
    }
}