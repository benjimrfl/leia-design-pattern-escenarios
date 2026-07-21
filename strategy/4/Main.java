public class Main {
    public static void main(String[] args) {
        PriceCalculator calculator = new PriceCalculator();
        System.out.println("Total: " + calculator.calculateTotal("percentage", 100.0));
        System.out.println("Total: " + calculator.calculateTotal("buyOneGetOne", 60.0));
    }
} // Marketing wants to run seasonal discount campaigns with new rules (loyalty tiers, flash sales) added and swapped frequently, without redeploying this calculation logic each time.
