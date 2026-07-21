public class Main {
    public static void main(String[] args) {
        WeatherStation station = new WeatherStation(new CurrentConditionsDisplay(), new ForecastDisplay(), new StatisticsDisplay());
        station.setMeasurements(24.5, 60);
        station.setMeasurements(26.0, 55);
    }
} // A third-party weather API wants to subscribe to these same readings, and a new heat-index display is planned, both without the station needing to know who is listening.
