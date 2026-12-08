
class BankAccount {
    long accountNumber;
    String accountHolderName;
    double balance;

    BankAccount(long accountNumber, String accountHolderName, double balance) {
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.balance = balance;
    }

    void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Amount deposited: " + amount);
        } else {
            System.out.println("Invalid deposit amount");
        }
    }

    void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount");
        } else if (amount <= balance) {
            balance -= amount;
            System.out.println("Amount withdrawn: " + amount);
        } else {
            System.out.println("Insufficient balance!");
        }
    }

    void displayBalance() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Holder: " + accountHolderName);
        System.out.println("Current Balance: " + balance);
        System.out.println("-------------------------");
    }

    public static void main(String[] args) {
        BankAccount account1 = new BankAccount(1001, "Arun", 5000);
        BankAccount account2 = new BankAccount(1002, "Priya", 8000);

        account1.deposit(2000);
        account1.withdraw(1500);
        account1.displayBalance();

        account2.withdraw(10000);
        account2.deposit(3000);
        account2.displayBalance();
    }
}
