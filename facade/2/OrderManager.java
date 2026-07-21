public class OrderManager {
    private DesignGenerator designer = new DesignGenerator();
    private PricingCalculator calculator = new PricingCalculator();
    private InventoryManager inventory = new InventoryManager();
    private ProductionScheduler scheduler = new ProductionScheduler();

    public void processOrder(String customerName, int quantity, String paperType) {
        designer.createDesign(customerName);
        double price = calculator.calculatePrice(quantity, paperType);
        System.out.println("Total price: " + price + "€");
        inventory.reservePaper(paperType, quantity);
        scheduler.scheduleProduction("JOB-" + customerName.toUpperCase());
        System.out.println("Order processed successfully.");
    }
} 

 // The order processing logic may grow to include payment verification, delivery tracking, customer notification and promotions
