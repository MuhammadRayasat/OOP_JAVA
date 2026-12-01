abstract class Account {
    abstract double interest();
}

class Savings extends Account {
    private double balance;

    Savings(double balance) {
        this.balance = balance;
    }

    @Override
    double interest() {
        return balance * 0.04; // 4% interest
    }
}

class Current extends Account {
    private double balance;

    Current(double balance) {
        this.balance = balance;
    }

    @Override
    double interest() {
        return balance * 0; // 0% interest
    }
}

public class Main3 {
    public static void main(String[] args) {
        Account savingsAccount = new Savings(1000);
        Account currentAccount = new Current(2000);

        System.out.println("Savings Account Interest: " + savingsAccount.interest());
        System.out.println("Current Account Interest: " + currentAccount.interest());
    }
}