package Module_2_Design_Patterns.Class_8_Strategy_Observer.Observer;
/** Observer: anything that wants to hear about weather changes. */
public interface WeatherSubscriber {
    void onWeatherUpdated();
}