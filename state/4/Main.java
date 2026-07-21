public class Main {
    public static void main(String[] args) {
        VendingMachine machine = new VendingMachine();
        machine.selectItem("Soda");
        machine.insertCoin(100);
        machine.insertCoin(100);
        machine.dispense();
    }
} // The vendor wants to add a maintenance mode and a coin-jam state, both of which would need their own checks sprinkled across every one of these methods.
