public class SmartLight extends SmartDevice {
    private int brightness;

    public SmartLight(String name, String location, String firmwareVersion) {
        super(name, location, firmwareVersion);
        this.brightness = 50;
    }

    @Override
    public void performAction() {
        brightness = Math.min(100, brightness + 10);
    }
}
