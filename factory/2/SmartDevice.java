public abstract class SmartDevice {
    protected String name;
    protected String location;
    protected boolean isOn;
    protected String firmwareVersion;

    public SmartDevice(String name, String location, String firmwareVersion) {
        this.name = name;
        this.location = location;
        this.firmwareVersion = firmwareVersion;
        this.isOn = false;
    }

    public void turnOn() {
        isOn = true;
    }

    public void turnOff() {
        isOn = false;
    }

    public abstract void performAction();

    @Override
    public String toString() {
        return "[" + name + " - " + location + "] Firmware: " + firmwareVersion + " | Estado: " + (isOn ? "ON" : "OFF");
    }
}
