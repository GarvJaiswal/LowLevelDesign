package Module_2_Design_Patterns.Class_8_Strategy_Observer.Observer;


public class iPhone implements WeatherSubscriber {
    private final WeatherService weatherService;

    @Override
    public void onWeatherUpdated() {
        System.out.println("Updated Weather on iPhone: " + weatherService.getTemp() + " C");
    }

    public iPhone(WeatherService weatherService) {
        this.weatherService = weatherService;
        weatherService.subscribe(this);
    }
}