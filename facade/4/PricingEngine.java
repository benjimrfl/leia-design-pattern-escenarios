public class PricingEngine {
    public double calculatePrice(String carModel, int days) {
        System.out.println("Calculating price for " + carModel + " over " + days + " days");
        return days * 45.0;
    }
}
