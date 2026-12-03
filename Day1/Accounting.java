class Account {
    int accountNumber;
    public void showAccount() {
        System.out.println("Account Number: " + accountNumber);
    }
}
class SavingsAccount extends Account {
    double interestRate;
    public void showSavingsDetails() {
        System.out.println("Interest Rate: " + interestRate + "%");
    }
}

class FixedDepositAccount extends SavingsAccount {
    int lockInYears;

    public void showFDDetails() {
        System.out.println("Lock-in Years: " + lockInYears);
    }
}
class Accounting {
    public static void main(String[] args) {
        FixedDepositAccount fd = new FixedDepositAccount();

        fd.accountNumber = 12345;
        fd.interestRate = 5.5;
        fd.lockInYears = 3;

        fd.showAccount();
        fd.showSavingsDetails();
        fd.showFDDetails();
    }
}