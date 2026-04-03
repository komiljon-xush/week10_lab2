package problem2;

public class BankApp {
    public static void main(String[] args) {
        BankAccount Bacc = new BankAccount(500.00);
        System.out.println("Balance: $" + Bacc.getBalance());

        double[] withdrawals = {200.00, 400.00, 100.00};

        for (double amount : withdrawals) {
            try {
                Bacc.withdraw(amount);

            } catch (InsufficientFundsException e) {
                System.out.println(e.getMessage());
            }
        }
    }



}


