public class EcoRouteCalculator {
    public double getEstimatedTimeMinutes(double distanceKm) {
        return (distanceKm / 50 * 60) + 10;
    }
}
