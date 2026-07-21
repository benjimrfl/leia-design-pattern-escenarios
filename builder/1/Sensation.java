public class Sensation {
    private final SensationType type;
    private final String description;

    public Sensation(SensationType type, String description) {
        this.type = type;
        this.description = description;
    }

    public SensationType getType() { return type; }
    public String getDescription() { return description; }
}
