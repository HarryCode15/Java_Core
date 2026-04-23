// Here Simply the DERIVED class inherits the properties of the BASE class, those can be accessed by creating the object of the DERIVED class.

// Base Class aka parent class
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

public class SingleInheritance {

    public static void main(String[] args) {
        SavingAccount sacc1 = new SavingAccount();
        sacc1.accountHolderName = "Harry";
        sacc1.balance = 20_0000;
        sacc1.intrestRate = 5.2;
        sacc1.deposit(3000);
        sacc1.applyIntrest();
    }
}

