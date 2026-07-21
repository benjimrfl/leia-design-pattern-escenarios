public class SmartThermostat extends SmartDevice {
    private double temperature;

    public SmartThermostat(String name, String location, String firmwareVersion) {
        super(name, location, firmwareVersion);
        this.temperature = 21.5;
    }

    @Override
    public void performAction() {
        temperature = 22.0;
    }
}
