public class PriceCalculator {
    public double calculateTotal(String discountType, double subtotal) {
        if (discountType.equals("none")) {
            return subtotal;
        } else if (discountType.equals("percentage")) {
            return subtotal * 0.9;
        } else if (discountType.equals("fixed")) {
            return Math.max(0, subtotal - 10);
        } else if (discountType.equals("buyOneGetOne")) {
            return subtotal * 0.5;
        } else {
            throw new IllegalArgumentException("Unknown discount type: " + discountType);
        }
    }
}
