public class MilkDecorator implements Beverage {
    private Beverage beverage;

    public MilkDecorator(Beverage beverage) {
        this.beverage = beverage;
    }

    public String getDescription() {
        return beverage.getDescription() + " + Milk";
    }

    public double getCost() {
        return beverage.getCost() + 0.40;
    }
}
