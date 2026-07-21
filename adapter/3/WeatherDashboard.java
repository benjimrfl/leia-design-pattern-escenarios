public class WeatherDashboard {
    private final WeatherSensor sensor;

    public WeatherDashboard(WeatherSensor sensor) {
        this.sensor = sensor;
    }

    public void display() {
        System.out.println("Temperature: " + sensor.getTemperatureCelsius() + "C, Humidity: " + sensor.getHumidityPercent() + "%");
    }
}
