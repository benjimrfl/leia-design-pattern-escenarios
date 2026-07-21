public class RentalPaymentProcessor {
    public void charge(String customerId, double amount) {
        System.out.println("Charged $" + amount + " to customer " + customerId);
    }
}
