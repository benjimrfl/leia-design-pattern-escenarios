public class Main {
    public static void main(String[] args) {
        Logger logger = new ConsoleLogger();
        OrderService orderService = new OrderService(logger);
        orderService.placeOrder("ORD-1001");

        ThirdPartyMetricsRecorder metrics = new ThirdPartyMetricsRecorder();
        metrics.record("order.placed", "ORD-1002", 1);
    }
} // The team is evaluating other observability vendors, each exposing a different recording API, and all of them need to plug into the existing logging calls throughout the codebase.
