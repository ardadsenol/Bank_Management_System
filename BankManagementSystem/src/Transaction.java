public class Transaction {
    private String transactionType;
    private double amount;
    private String sourceAccountNumber;
    private String targetAccountNumber;
    private String description;

    public Transaction(String transactionType, double amount, String sourceAccountNumber, String targetAccountNumber, String description) {
        this.transactionType = transactionType;
        this.amount = amount;
        this.sourceAccountNumber = sourceAccountNumber;
        this.targetAccountNumber = targetAccountNumber;
        this.description = description;
    }

    // Getter and Setter Methods
  
    public String toString() {
        return "Transaction Type: " + transactionType +
               "\nAmount: " + amount +
               "\nSource Account Number: " + sourceAccountNumber +
               "\nTarget Account Number: " + targetAccountNumber +
               "\nDescription: " + description;
    }
}
