public class Main {
    public static void main(String[] args) {
        BankAccount account = new BankAccount();
        account.deposit(100);
        account.withdraw(150);
        account.freeze();
        account.withdraw(10);
        account.deposit(200);
    }
} // Compliance is asking for a new under-review status with its own set of allowed operations, which means touching every one of these conditional blocks again.
