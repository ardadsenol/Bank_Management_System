
public class TestBankSystem {
	    public static void main(String[] args) {
	        bank bank = new bank();
	        Account senderAccount = new Account("Sender", "12345", 1000.0);
	        Account receiverAccount = new Account("Receiver", "67890", 500.0);
	        String billNumber = "XYZ123";
	        double paymentAmount = 200.0;
	        String newAddress = "New Address";

	        // Scenario 1: Transfer Funds
	        boolean transferResult1 = bank.transferFunds(senderAccount, receiverAccount, 300.0);
	        if (transferResult1) {
	            System.out.println("Funds transfer was successful.");
	        } else {
	            System.out.println("Funds transfer failed.");
	        }

	        // Scenario 2: Bill Payment
	        boolean paymentResult = bank.makeBillPayment(senderAccount, paymentAmount, billNumber);
	        if (paymentResult) {
	            System.out.println("Bill payment was successful.");
	        } else {
	            System.out.println("Bill payment failed.");
	        }

	        // Scenario 3: Account Update
	        boolean updateResult = bank.updateAccount(senderAccount, newAddress);
	        if (updateResult) {
	            System.out.println("Account update was successful.");
	        } else {
	            System.out.println("Account update failed.");
	        }

	        // Scenario 4: Non-Existing Account Transfer
	        Account nonExistingAccount = null; // Incomplete account
	        boolean transferResult2 = bank.transferFunds(senderAccount, nonExistingAccount, 300.0);
	        if (transferResult2) {
	            System.out.println("Funds transfer to the existing account was successful.");
	        } else {
	            System.out.println("Funds transfer to the non-existing account failed.");
	        }

	        // Scenario 5: Insufficient Funds Transfer
	        double insufficientTransferAmount = 1200.0; // Insufficient funds
	        boolean transferResult3 = bank.transferFunds(senderAccount, receiverAccount, insufficientTransferAmount);
	        if (transferResult3) {
	            System.out.println("Funds transfer was successful.");
	        } else {
	            System.out.println("Insufficient funds transfer. Insufficient balance in the source account.");
	        }
	    }
	}
