// Here there are multiple DERIVED classes but one Main parent at the top. 
// These classes inherit the propertieds of their BASE class in a ladder format. par1 -> child1[par2] -> child2[par2] -> child3[last child].

// Base Class aka paarent class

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



public class Main {

    public static void main(String[] args) {
        PremiumSavingAccount sacc1 = new PremiumSavingAccount();
        sacc1.accountHolderName = "Harry";
        sacc1.balance = 10_000;
        sacc1.intrestRate = 5;
        sacc1.deposit(3000);
        sacc1.applyIntrest();

        sacc1.bonous = 2;
        sacc1.applyBonous();
    }
}