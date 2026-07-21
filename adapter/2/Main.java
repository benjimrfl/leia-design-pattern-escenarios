public class Main {
    public static void main(String[] args) {
        Smartphone phone = new Smartphone();
        UniversalCharger charger = new UniversalCharger();

        charger.chargeDevice(phone);

        OldCamera camera = new OldCamera();
        UniversalCharger cameraCharger = new UniversalCharger();
        cameraCharger.chargeDevice(camera);
        camera.connectMiniUSB();
    }
} // Support for additional legacy connectors (e.g., FireWire, Serial Port) may be needed, requiring adaptation to modern USB-C chargers.
