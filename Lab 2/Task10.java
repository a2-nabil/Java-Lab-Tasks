class Account {
    protected String accountNumber;
    protected double balance;

    public Account(String accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    public void displayBalance() {
        System.out.println("Account " + accountNumber + " balance: " + balance);
    }
}

class SavingsAccount extends Account {
    private double interestRate;

    public SavingsAccount(String accountNumber, double balance, double interestRate) {
        super(accountNumber, balance);
        this.interestRate = interestRate;
    }

    public void addInterest() {
        balance = balance + balance * interestRate;
        System.out.println("Interest added to account " + accountNumber);
    }
}

class CheckingAccount extends Account {
    private double overdraftLimit;

    public CheckingAccount(String accountNumber, double balance, double overdraftLimit) {
        super(accountNumber, balance);
        this.overdraftLimit = overdraftLimit;
    }

    public void withdraw(double amount) {
        balance = balance - amount;
        System.out.println("Withdrew " + amount + " from checking account " + accountNumber);
    }
}

public class Task10 {
    public static void main(String[] args) {
        SavingsAccount nxtSavingsAccount = new SavingsAccount("SA001", 1000.0, 0.05);
        CheckingAccount nxtCheckingAccount = new CheckingAccount("CA001", 500.0, 200.0);
        nxtSavingsAccount.displayBalance();
        nxtSavingsAccount.addInterest();
        nxtSavingsAccount.displayBalance();
        nxtCheckingAccount.displayBalance();
        nxtCheckingAccount.withdraw(700.0);
        nxtCheckingAccount.displayBalance();
    }
}
