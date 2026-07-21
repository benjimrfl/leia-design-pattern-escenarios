public class Main {
    public static void main(String[] args) {
        double amount = 49.99;

        PaymentProcessor processor = new PaymentProcessor() {
            public void processPayment(double amount) {
                System.out.println("Processed payment of $" + amount);
            }
        };

        CheckoutService checkout = new CheckoutService(processor);
        checkout.checkout(amount);

        FastPayAPI fastPay = new FastPayAPI("secure-token");
        CheckoutService fastPayCheckout = new CheckoutService(fastPay);
        fastPay.makeTransaction("secure-token", (int)(amount * 100));
    }
} // Future payment systems may offer different APIs with varying formats and tokens, requiring seamless integration without modifying core logic.
