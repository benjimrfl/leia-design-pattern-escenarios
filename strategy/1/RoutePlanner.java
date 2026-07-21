public class RoutePlanner {
    private double distanceKm;

    public RoutePlanner(double distanceKm) {
        this.distanceKm = distanceKm;
    }

    public double calculateEstimatedTime(FastestRouteCalculator fast, ShortestRouteCalculator shortR, EcoRouteCalculator eco) {
        if (fast != null) {
            return fast.getEstimatedTimeMinutes(distanceKm);
        } else if (shortR != null) {
            return shortR.getEstimatedTimeMinutes(distanceKm);
        } else if (eco != null) {
            return eco.getEstimatedTimeMinutes(distanceKm);
        }
        throw new IllegalArgumentException("No route calculator provided");
    }
} // As routing methods evolve (e.g., real-time traffic, scenic routes, toll-free options), strategies should be pluggable without modifying the planner.
