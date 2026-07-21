public class DeliveryDispatcher {
    public void dispatch(double weightKg, String destination) {
        Transport transport;
        if (weightKg > 500) {
            transport = new Truck();
        } else if (weightKg > 20) {
            transport = new Car();
        } else {
            transport = new Motorcycle();
        }
        transport.deliver(destination);
    }
}
