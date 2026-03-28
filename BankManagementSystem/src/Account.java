public class Account {
    private String accountNumber;
    private double balance;
    public Account(String accountHolder, String accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    // Getter and Setter Methods

    public double getBalance() {
        return balance;
    }

    public void withdraw(double amount) {
        balance -= amount;
    }

    public void deposit(double amount) {
        balance += amount;
    }

    public void setAddress(String address) {
    }

    public String getAccountNumber() {
        return accountNumber;
    }
}
