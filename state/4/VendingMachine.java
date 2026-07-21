public class VendingMachine {
    private String state = "idle";
    private int insertedCents = 0;
    private static final int PRICE_CENTS = 150;

    public void selectItem(String item) {
        if (state.equals("idle")) {
            state = "itemSelected";
            System.out.println("Selected: " + item);
        } else if (state.equals("itemSelected")) {
            System.out.println("Item already selected. Insert coins or cancel.");
        } else if (state.equals("soldOut")) {
            System.out.println("Item sold out.");
        } else {
            System.out.println("Cannot select item right now.");
        }
    }

    public void insertCoin(int cents) {
        if (state.equals("itemSelected") || state.equals("hasFunds")) {
            insertedCents += cents;
            System.out.println("Inserted " + cents + " cents. Total: " + insertedCents);
            if (insertedCents >= PRICE_CENTS) {
                state = "hasFunds";
            }
        } else {
            System.out.println("Select an item before inserting coins.");
        }
    }

    public void dispense() {
        if (state.equals("hasFunds") && insertedCents >= PRICE_CENTS) {
            System.out.println("Dispensing item. Change: " + (insertedCents - PRICE_CENTS));
            insertedCents = 0;
            state = "idle";
        } else {
            System.out.println("Cannot dispense yet.");
        }
    }
}
