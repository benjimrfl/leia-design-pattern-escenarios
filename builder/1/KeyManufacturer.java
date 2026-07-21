public class KeyManufacturer {
    private final String name;
    private final MechanismType mechanism;
    private final double keyWeight;

    public KeyManufacturer(String name, MechanismType mechanism, double keyWeight) {
        this.name = name;
        this.mechanism = mechanism;
        this.keyWeight = keyWeight;
    }

    public String getName() { return name; }
    public MechanismType getMechanism() { return mechanism; }
    public double getKeyWeight() { return keyWeight; }
}
