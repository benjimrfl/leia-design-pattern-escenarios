public class SmartBlind extends SmartDevice {
    private int position;

    public SmartBlind(String name, String location, String firmwareVersion) {
        super(name, location, firmwareVersion);
        this.position = 0;
    }

    @Override
    public void performAction() {
        position = 50;
    }
}
