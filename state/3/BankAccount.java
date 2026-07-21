public class BankAccount {
    private String status = "active";
    private double balance = 0;

    public void deposit(double amount) {
        if (status.equals("closed")) {
            System.out.println("Cannot deposit, account is closed.");
        } else {
            balance += amount;
            System.out.println("Deposited " + amount + ". Balance: " + balance);
            if (balance < 0 && status.equals("active")) {
                status = "overdrawn";
            } else if (balance >= 0 && status.equals("overdrawn")) {
                status = "active";
            }
        }
    }

    public void withdraw(double amount) {
        if (status.equals("frozen")) {
            System.out.println("Cannot withdraw, account is frozen.");
        } else if (status.equals("closed")) {
            System.out.println("Cannot withdraw, account is closed.");
        } else {
            balance -= amount;
            System.out.println("Withdrew " + amount + ". Balance: " + balance);
            if (balance < 0) {
                status = "overdrawn";
            }
        }
    }

    public void freeze() {
        if (status.equals("active") || status.equals("overdrawn")) {
            status = "frozen";
            System.out.println("Account frozen.");
        } else {
            System.out.println("Cannot freeze account in state: " + status);
        }
    }

    public void close() {
        if (status.equals("active")) {
            status = "closed";
            System.out.println("Account closed.");
        } else {
            System.out.println("Cannot close account in state: " + status);
        }
    }
}
