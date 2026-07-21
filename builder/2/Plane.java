public class Plane {
    private Engine engine;
    private String manufacturer;
    private String airline;
    private FlightType flightType;
    private int seatCount;
    private FuelType fuelType;
    private boolean hasWifi;
    private boolean hasEntertainmentSystem;
    private Dimensions dimensions;
    private NavigationSystem navigationSystem;

    public Plane(Engine engine, String manufacturer, String airline,
                 FlightType flightType, int seatCount, FuelType fuelType,
                 boolean hasWifi, boolean hasEntertainmentSystem,
                 Dimensions dimensions, NavigationSystem navigationSystem) {
        this.engine = engine;
        this.manufacturer = manufacturer;
        this.airline = airline;
        this.flightType = flightType;
        this.seatCount = seatCount;
        this.fuelType = fuelType;
        this.hasWifi = hasWifi;
        this.hasEntertainmentSystem = hasEntertainmentSystem;
        this.dimensions = dimensions;
        this.navigationSystem = navigationSystem;
    }
}

class Engine {
    private String model;
    private int power;

    public Engine(String model, int power) {
        this.model = model;
        this.power = power;
    }
}

enum FlightType {
    DOMESTIC,
    CONTINENTAL,
    INTERCONTINENTAL
}

enum FuelType {
    JET_A,
    JET_A1,
    BIOFUEL,
    ELECTRIC
}

class Dimensions {
    private double length;
    private double wingspan;
    private double height;

    public Dimensions(double length, double wingspan, double height) {
        this.length = length;
        this.wingspan = wingspan;
        this.height = height;
    }
}

class NavigationSystem {
    private boolean hasGPS;
    private boolean hasAutopilot;
    private String version;

    public NavigationSystem(boolean hasGPS, boolean hasAutopilot, String version) {
        this.hasGPS = hasGPS;
        this.hasAutopilot = hasAutopilot;
        this.version = version;
    }
} // Additional aircraft configurations (e.g., autonomous flight capabilities, hybrid engines, cargo adaptations) may be required, increasing constructor complexity.
