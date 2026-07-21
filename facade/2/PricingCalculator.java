public class PricingCalculator {
    public double calculatePrice(int quantity, String paperType) {
        double base = paperType.equals("premium") ? 1.5 : 1.0;
        return quantity * base;
    }
}
