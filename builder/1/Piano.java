public class Piano {
    private final String brand;
    private final int numberOfKeys;
    private final KeyManufacturer keyManufacturer;
    private final PianoType type;
    private final Sensation sensation;

    public Piano(String brand,
                 int numberOfKeys,
                 KeyManufacturer keyManufacturer,
                 PianoType type,
                 Sensation sensation) {
        this.brand = brand;
        this.numberOfKeys = numberOfKeys;
        this.keyManufacturer = keyManufacturer;
        this.type = type;
        this.sensation = sensation;
    }

    public String getBrand() { return brand; }
    public int getNumberOfKeys() { return numberOfKeys; }
    public KeyManufacturer getKeyManufacturer() { return keyManufacturer; }
    public PianoType getType() { return type; }
    public Sensation getSensation() { return sensation; }
}
