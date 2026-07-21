public class Main {
    public static void main(String[] args) {
        WeatherSensor sensor = new WeatherSensor() {
            public double getTemperatureCelsius() {
                return 21.5;
            }
            public int getHumidityPercent() {
                return 50;
            }
        };
        WeatherDashboard dashboard = new WeatherDashboard(sensor);
        dashboard.display();

        LegacyWeatherStation legacyStation = new LegacyWeatherStation();
        String xml = legacyStation.fetchXmlReading();
        System.out.println("Raw legacy reading: " + xml);
    }
} // More legacy stations from different vendors, each with its own proprietary reading format, may need to feed the same dashboard without changing its code.
