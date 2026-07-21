public class DeviceRegistrationService {
    public SmartDevice registerDevice(String type, String name, String location, String firmwareVersion) {
        SmartDevice device;
        if (type.equalsIgnoreCase("light")) {
            device = new SmartLight(name, location, firmwareVersion);
        } else if (type.equalsIgnoreCase("blind")) {
            device = new SmartBlind(name, location, firmwareVersion);
        } else if (type.equalsIgnoreCase("speaker")) {
            device = new SmartSpeaker(name, location, firmwareVersion);
        } else if (type.equalsIgnoreCase("thermostat")) {
            device = new SmartThermostat(name, location, firmwareVersion);
        } else if (type.equalsIgnoreCase("plug")) {
            device = new SmartPlug(name, location, firmwareVersion);
        } else {
            throw new IllegalArgumentException("Tipo de dispositivo no válido: " + type);
        }

        device.turnOn();
        device.performAction();
        return device;
    }
} // As smart home ecosystems evolve, more device types (e.g., smart fridge, smart mirror) may be registered dynamically by external providers.
