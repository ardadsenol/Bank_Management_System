public class bank {
    public bank() {
        new HeadOffice("Head Office", "Head Office Address");
        new BranchOffice("Branch 1", "Branch 1 Address");
        new BranchOffice("Branch 2", "Branch 2 Address");
        new BranchOffice("Branch 3", "Branch 3 Address");
    }

    public boolean transferFunds(Account sourceAccount, Account targetAccount, double amount) {
    	if (sourceAccount == null) {
            System.out.println("Source account is null. Funds transfer failed.");
            return false;
        }

        if (targetAccount == null) {
            System.out.println("Target account is null. Funds transfer failed.");
            return false;
        }

        if (sourceAccount.getBalance() >= amount) {
            sourceAccount.withdraw(amount);
            targetAccount.deposit(amount);
            System.out.println("Funds transfer was successful.");
            return true;
        } else {
            System.out.println("Funds transfer failed. Insufficient balance in the source account.");
            return false;
        }
    }

    public boolean makeBillPayment(Account account, double paymentAmount, String billNumber) {
        if (account.getBalance() >= paymentAmount) {
            account.withdraw(paymentAmount);
            System.out.println("Bill payment for bill number " + billNumber + " was successful.");
            return true;
        } else {
            System.out.println("Bill payment for bill number " + billNumber + " failed. Insufficient balance in the account.");
            return false;
        }
    }

    public boolean updateAccount(Account account, String newAddress) {
        if (account != null) {
            account.setAddress(newAddress);
            System.out.println("Account update for account number " + account.getAccountNumber() + " was successful.");
            return true;
        } else {
            System.out.println("Account update failed. Account not found.");
            return false;
        }
    }
}
