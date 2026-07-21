public class Main {
    public static void main(String[] args) {
        Beverage order = new Espresso();
        order = new MilkDecorator(order);
        order = new CaramelDecorator(order);

        System.out.println(order.getDescription() + " -> $" + order.getCost());
    }
} // New add-ons (whipped cream, extra shots, flavored syrups) keep being requested, and customers want to combine any number of them on top of any base drink.
