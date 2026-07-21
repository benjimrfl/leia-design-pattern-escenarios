public class Product implements OrderItem {
    private final String name;
    private final double price;

    public Product(String name, double price) {
        this.name = name;
        this.price = price;
    }

    public double getPrice() {
        return price;
    }

    public void print() {
        System.out.println("- " + name + ": " + price + "€");
    }
}
