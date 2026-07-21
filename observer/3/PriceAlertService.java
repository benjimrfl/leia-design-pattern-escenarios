public class PriceAlertService {
    public void update(String symbol, double price) {
        if (price > 100) {
            System.out.println("Alert: " + symbol + " crossed $100");
        }
    }
}
