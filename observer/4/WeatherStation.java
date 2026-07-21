public class WeatherStation {
    private double temperature;
    private double humidity;
    private CurrentConditionsDisplay currentDisplay;
    private ForecastDisplay forecastDisplay;
    private StatisticsDisplay statisticsDisplay;

    public WeatherStation(CurrentConditionsDisplay currentDisplay, ForecastDisplay forecastDisplay, StatisticsDisplay statisticsDisplay) {
        this.currentDisplay = currentDisplay;
        this.forecastDisplay = forecastDisplay;
        this.statisticsDisplay = statisticsDisplay;
    }

    public void setMeasurements(double temperature, double humidity) {
        this.temperature = temperature;
        this.humidity = humidity;
        currentDisplay.update(temperature, humidity);
        forecastDisplay.update(temperature, humidity);
        statisticsDisplay.update(temperature, humidity);
    }
}
