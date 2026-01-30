class BankAccount {
    String accountNumber;
    double balance;
    
    BankAccount() {
        this.accountNumber = "000000";
        this.balance = 0.0;
    }
    
    BankAccount(double balance) {
        this.accountNumber = "000000";
        this.balance = balance;
    }
    
    void display() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Balance: " + balance);
        System.out.println();
    }
}

public class Task10 {
    public static void main(String[] args) {
        BankAccount acc1 = new BankAccount();
        BankAccount acc2 = new BankAccount(5000.00);
        
        System.out.println("Account 1 (No parameters):");
        acc1.display();
        
        System.out.println("Account 2 (With initial balance):");
        acc2.display();
    }
}
