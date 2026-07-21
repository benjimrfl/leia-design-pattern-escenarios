public class Main {
    public static void main(String[] args) {
        StockTicker ticker = new StockTicker("ACME", new PortfolioDashboard(), new PriceAlertService(), new TradingBot());
        ticker.setPrice(95.0);
        ticker.setPrice(102.0);
    }
} // A new mobile push-notification service and a compliance audit logger both need to react to every price change too, without the ticker knowing about them in advance.
