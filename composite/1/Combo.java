public class Combo {
    private final String name;
    private final List<Object> items = new ArrayList<>();

    public Combo(String name) {
        this.name = name;
    }

    public void addItem(Object item) {
        items.add(item);
    }

    public double getTotalPrice() {
        double total = 0.0;
        for (Object item : items) {
            if (item instanceof Product) {
                total += ((Product) item).getPrice();
            } else if (item instanceof Combo) {
                total += ((Combo) item).getTotalPrice();
            }
        }
        return total;
    }

    public void printItems() {
        System.out.println("Combo: " + name);
        for (Object item : items) {
            if (item instanceof Product) {
                ((Product) item).print();
            } else if (item instanceof Combo) {
                ((Combo) item).printItems();
            }
        }
    }
} // As product catalogs grow, bundles may include nested combos, requiring recursive operations over uniform interfaces.
