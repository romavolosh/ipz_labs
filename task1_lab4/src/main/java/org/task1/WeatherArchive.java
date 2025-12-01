package org.task1;

public class WeatherArchive implements WeatherObserver {

    @Override
    public void update(double temperature, double humidity, String skyCondition) {
        System.out.println("[Archive] Запис у лог: {Temp: " + temperature +
                ", Hum: " + humidity + ", Sky: " + skyCondition + "}");
    }
}