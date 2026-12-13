class BankAccount{
    private String owner;
    private long balance;

    BankAccount(){};
    
    BankAccount(String owner){
        this.owner = owner;
    }
    
}

class  SavingAccount extends BankAccount{
//in this case the compile run in to error
    //SavingAccount(){}

    SavingAccount(){};

    SavingAccount(String woner){
        super(woner);
    }
 
}


public class Inheritance {
    public static void main(String[] args) {

        BankAccount b = new SavingAccount();

        SavingAccount s = new SavingAccount();
        SavingAccount a = new SavingAccount();

        BankAccount [] accounts = {b, s, a};

        for (BankAccount bankAccount : accounts) {
            System.out.println(bankAccount);
        }
        
    }
}
