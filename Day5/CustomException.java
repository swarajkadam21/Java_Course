
package Day5;

public class CustomException {

    // Custom Exception
    static class InsufficientBalanceException extends Exception {

        public InsufficientBalanceException(String message) {
            super(message);
        }
    }

    // Bank Account class
    static class BankAccount {

        private double balance = 5000;

        public void withdraw(double amount)
                throws InsufficientBalanceException {

            if (amount <= 0) {
                throw new InsufficientBalanceException(
                    "Amount must be greater than zero."
                );
            }

            if (amount > balance) {
                throw new InsufficientBalanceException(
                    "Insufficient balance!"
                );
            }

            balance = balance - amount;

            System.out.println("Withdrawal successful.");
            System.out.println("Remaining balance: " + balance);
        }
    }

    public static void main(String[] args) {

        BankAccount account = new BankAccount();

        try {
            account.withdraw(2000);
        }
        catch (InsufficientBalanceException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}

