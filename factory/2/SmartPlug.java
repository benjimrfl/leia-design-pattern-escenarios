public class SmartPlug extends SmartDevice {
    private int powerLimit;

    public SmartPlug(String name, String location, String firmwareVersion) {
        super(name, location, firmwareVersion);
        this.powerLimit = 2000;
    }

    @Override
    public void performAction() {
        powerLimit = 1800;
    }
}
