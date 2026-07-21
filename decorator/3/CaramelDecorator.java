public class CaramelDecorator implements Beverage {
    private Beverage beverage;

    public CaramelDecorator(Beverage beverage) {
        this.beverage = beverage;
    }

    public String getDescription() {
        return beverage.getDescription() + " + Caramel";
    }

    public double getCost() {
        return beverage.getCost() + 0.60;
    }
}
