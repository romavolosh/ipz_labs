package org.task1;

public class WeatherApp implements WeatherObserver {
    private String userName;

    public WeatherApp(String userName) {
        this.userName = userName;
    }

    @Override
    public void update(double temperature, double humidity, String skyCondition) {
        System.out.println("[WeatherApp] Привіт, " + userName + "! На вулиці зараз " +
                skyCondition + ", температура: " + temperature + "°C.");
    }
}