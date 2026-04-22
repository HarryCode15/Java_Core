public class Main {

    public static void main(String[] args) {
        PremiumSavingAccount sacc1 = new PremiumSavingAccount();
        // sacc1.accountHolderName = "Harry";
        // sacc1.balance = 10_000;
        // sacc1.intrestRate = 5;
        // sacc1.deposit(3000);
        // sacc1.applyIntrest();

        // sacc1.bonous = 2;
        // sacc1.applyBonous();

        CurrentAccount curAcc = new CurrentAccount();

        curAcc.balance = 1000;
        curAcc.overDraftLimit = 1000;
        curAcc.withdraw(2000);
    }
}




class Account {

    String accountHolderName;
    double balance;

    void deposit(double amount) {
        balance += amount;
        System.out.println("Updated Balance fom Base class : " + balance);
    }
}

// Derived Class aka child class
class SavingAccount extends Account {

    double intrestRate;

    void applyIntrest() {
        double intrest = (balance * intrestRate) / 100;
        balance += intrest;
        System.err.println("Balance form Derived class : "+balance);
    }
}

//Multi Level class
class PremiumSavingAccount extends SavingAccount{
    double bonous;

    public void applyBonous(){
        balance += (balance * bonous) / 100;
        System.err.println("Balance form Bonouis(multilevel inherited) class : "+balance);
    }
}

// Hierarchical
class CurrentAccount extends Account{
    double overDraftLimit;
    void withdraw(double amount){
        if(amount<=(balance+overDraftLimit)){
            balance -= amount;
            System.out.println("Remaing Balance is : "+balance);
        }else{
            System.out.println("Insuficient balance, overdraft limit exceeded");
        }
    }
}
