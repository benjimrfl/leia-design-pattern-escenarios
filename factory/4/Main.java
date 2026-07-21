public class Main {
    public static void main(String[] args) {
        DeliveryDispatcher dispatcher = new DeliveryDispatcher();
        dispatcher.dispatch(5.0, "Downtown");
        dispatcher.dispatch(800.0, "Warehouse District");
    }
} // The logistics company is adding drone deliveries and cargo ships for international orders, both of which would need their own branch in this same selection logic.
