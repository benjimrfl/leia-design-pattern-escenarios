public class SmartSpeaker extends SmartDevice {
    private int volume;

    public SmartSpeaker(String name, String location, String firmwareVersion) {
        super(name, location, firmwareVersion);
        this.volume = 30;
    }

    @Override
    public void performAction() {
        volume = Math.min(100, volume + 5);
    }
}
