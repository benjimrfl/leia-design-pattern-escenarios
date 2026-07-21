public class OrderService {
    private final Logger logger;

    public OrderService(Logger logger) {
        this.logger = logger;
    }

    public void placeOrder(String orderId) {
        logger.log("INFO", "Order placed: " + orderId);
    }
}
